package com.g4.game_tracker_backend.aplicacao.journal;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import com.g4.game_tracker_backend.aplicacao.compartilhado.ExecutorDeTransacao;
import com.g4.game_tracker_backend.aplicacao.identidade.VerificadorDeAcesso;
import com.g4.game_tracker_backend.aplicacao.moderacao.EstadoPublico;
import com.g4.game_tracker_backend.dominio.biblioteca.acervo.BibliotecaRepositorio;
import com.g4.game_tracker_backend.dominio.catalogo.JogoRepositorio;
import com.g4.game_tracker_backend.dominio.catalogo.StatusCatalogo;
import com.g4.game_tracker_backend.dominio.compartilhado.RecursoNaoEncontradoException;
import com.g4.game_tracker_backend.dominio.compartilhado.RegraDeNegocioException;
import com.g4.game_tracker_backend.dominio.journal.AnexoJournalRepositorio;
import com.g4.game_tracker_backend.dominio.journal.EntradaDeJournal;
import com.g4.game_tracker_backend.dominio.journal.EntradaDeJournalRepositorio;
import com.g4.game_tracker_backend.dominio.journal.ImagemDoJournal;
import com.g4.game_tracker_backend.dominio.journal.RevisaoJournal;
import com.g4.game_tracker_backend.dominio.journal.RevisaoJournalRepositorio;
import com.g4.game_tracker_backend.dominio.compartilhado.Pagina;
import com.g4.game_tracker_backend.dominio.moderacao.TipoConteudo;

/** Casos de uso do diário manual. Entrada e imagens são gravadas ou desfeitas juntas. */
public class GerenciarJournal {
    public record DadosEntrada(UUID jogoId, LocalDate dataSessao, String titulo, String texto,
            List<String> tags, boolean contemSpoiler) { }

    private final EntradaDeJournalRepositorio entradas;
    private final AnexoJournalRepositorio anexos;
    private final JogoRepositorio jogos;
    private final VerificadorDeAcesso acesso;
    private final ExecutorDeTransacao transacao;
    private final Clock relogio;
    private final EstadoPublico moderacao;
    private final BibliotecaRepositorio biblioteca;
    private final RevisaoJournalRepositorio revisoes;

    public GerenciarJournal(EntradaDeJournalRepositorio entradas, AnexoJournalRepositorio anexos,
            JogoRepositorio jogos, VerificadorDeAcesso acesso, ExecutorDeTransacao transacao, Clock relogio,
            EstadoPublico moderacao, BibliotecaRepositorio biblioteca, RevisaoJournalRepositorio revisoes) {
        this.entradas = entradas;
        this.anexos = anexos;
        this.jogos = jogos;
        this.acesso = acesso;
        this.transacao = transacao;
        this.relogio = relogio;
        this.moderacao = moderacao;
        this.biblioteca = biblioteca;
        this.revisoes = revisoes;
    }

    public EntradaDeJournal criar(DadosEntrada dados, List<ImagemDoJournal> imagens) {
        return transacao.executar(() -> {
            UUID dono = acesso.usuarioAtualId();
            validarDados(dono, dados, true);
            var entrada = EntradaDeJournal.criarManual(dono, dados.jogoId(),
                    dados.dataSessao().atStartOfDay(ZoneOffset.UTC).toInstant(), dados.titulo(), dados.texto(),
                    dados.tags(), dados.contemSpoiler(), relogio.instant());
            var completa = prepararImagens(entrada, imagens, dono);
            entradas.salvar(entrada);
            gravarImagens(entrada, completa, imagens);
            entradas.salvar(completa);
            revisoes.acrescentar(RevisaoJournal.registrar(completa, 1, dono, relogio.instant(), null));
            return completa;
        });
    }

    public EntradaDeJournal editar(UUID id, DadosEntrada dados, List<UUID> manter, List<ImagemDoJournal> imagens) {
        return editar(id, dados, manter, imagens, null);
    }

    private EntradaDeJournal editar(UUID id, DadosEntrada dados, List<UUID> manter,
            List<ImagemDoJournal> imagens, Integer restauradaDe) {
        return transacao.executar(() -> {
            UUID dono = acesso.usuarioAtualId();
            var anterior = buscarParaAlterar(id);
            // F-14: entrada oculta ou removida pela moderação não pode ser editada.
            moderacao.exigirAtivo(TipoConteudo.JOURNAL, id);
            anterior.exigirEdicaoManual(dono);
            validarDados(dono, dados, dados != null && !Objects.equals(anterior.jogoId(), dados.jogoId()));
            var editada = anterior.editar(dono, dados.jogoId(),
                    dados.dataSessao().atStartOfDay(ZoneOffset.UTC).toInstant(), dados.titulo(), dados.texto(),
                    dados.tags(), dados.contemSpoiler(), relogio.instant());
            var mantida = editada.manterAnexos(dono, manter == null
                    ? anterior.anexos().stream().map(a -> a.id()).toList() : manter, relogio.instant());
            var completa = prepararImagens(mantida, imagens, dono);
            for (var anexo : anterior.anexos()) {
                if (mantida.anexos().stream().noneMatch(a -> a.id().equals(anexo.id()))) {
                    anexos.remover(id, anexo.id());
                }
            }
            gravarImagens(mantida, completa, imagens);
            entradas.salvar(completa);
            int numero = revisoes.ultimoNumero(id);
            if (numero == 0) {
                revisoes.acrescentar(RevisaoJournal.registrar(anterior, 1, dono, anterior.atualizadaEm(), null));
                numero = 1;
            }
            if (restauradaDe != null || !RevisaoJournal.registrar(anterior, 1, dono, relogio.instant(), null).correspondeA(completa)) {
                revisoes.acrescentar(RevisaoJournal.registrar(completa, numero + 1, dono, relogio.instant(), restauradaDe));
            }
            return completa;
        });
    }

    public EntradaDeJournal anexarImagem(UUID id, ImagemDoJournal imagem) {
        return transacao.executar(() -> {
            UUID dono = acesso.usuarioAtualId();
            var anterior = buscarParaAlterar(id);
            // F-14: entrada oculta ou removida pela moderação não pode ser editada.
            moderacao.exigirAtivo(TipoConteudo.JOURNAL, id);
            var completa = prepararImagens(anterior, List.of(imagem), dono);
            gravarImagens(anterior, completa, List.of(imagem));
            entradas.salvar(completa);
            return completa;
        });
    }

    public void excluir(UUID id) {
        transacao.executarSemRetorno(() -> {
            var entrada = buscarParaAlterar(id);
            entrada.exigirEdicaoManual(acesso.usuarioAtualId());
            revisoes.excluirDaEntrada(id);
            entradas.remover(id);
        });
    }

    public Pagina<RevisaoJournal> historico(UUID id, int pagina, int tamanho) {
        return transacao.consultar(() -> {
            var entrada = entradas.buscarPorId(id)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Entrada não encontrada"));
            entrada.exigirEdicaoManual(acesso.usuarioAtualId());
            moderacao.exigirAtivo(TipoConteudo.JOURNAL, id);
            if (pagina < 1 || tamanho < 1 || tamanho > 50) {
                throw new RegraDeNegocioException("Informe uma página positiva e tamanho entre 1 e 50");
            }
            return revisoes.listar(id, pagina, tamanho);
        });
    }

    public EntradaDeJournal restaurar(UUID id, int numero) {
        return transacao.executar(() -> {
            var atual = buscarParaAlterar(id);
            UUID dono = acesso.usuarioAtualId();
            atual.exigirEdicaoManual(dono);
            moderacao.exigirAtivo(TipoConteudo.JOURNAL, id);
            var revisao = revisoes.buscar(id, numero)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Revisão não encontrada"));
            if (numero == revisoes.ultimoNumero(id)) {
                throw new RegraDeNegocioException("Esta revisão já é a versão atual");
            }
            var dados = new DadosEntrada(revisao.jogoId(), revisao.dataSessao(), revisao.titulo(),
                    revisao.texto(), revisao.tags(), revisao.contemSpoiler());
            validarDados(dono, dados, !Objects.equals(atual.jogoId(), dados.jogoId()));
            // A restauração conserva somente os anexos atuais, nunca arquivos das versões antigas.
            return editar(id, dados, null, List.of(), numero);
        });
    }

    private EntradaDeJournal prepararImagens(EntradaDeJournal entrada, List<ImagemDoJournal> imagens, UUID dono) {
        var resultado = entrada;
        for (var imagem : imagens == null ? List.<ImagemDoJournal>of() : imagens) {
            resultado = resultado.anexar(dono, imagem.metadados(), relogio.instant());
        }
        return resultado;
    }

    private void gravarImagens(EntradaDeJournal anterior, EntradaDeJournal completa, List<ImagemDoJournal> imagens) {
        if (imagens == null) return;
        int inicio = anterior.anexos().size();
        for (int i = 0; i < imagens.size(); i++) {
            anexos.adicionar(completa.id(), completa.anexos().get(inicio + i), imagens.get(i).conteudo());
        }
    }

    private EntradaDeJournal buscarParaAlterar(UUID id) {
        return entradas.buscarParaAlterar(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Entrada não encontrada"));
    }

    /** Entradas manuais só podem se referir a jogos da biblioteca do próprio usuário (entradas automáticas não passam aqui). */
    private void validarDados(UUID dono, DadosEntrada dados, boolean verificarJogo) {
        if (dados == null || dados.dataSessao() == null) {
            throw new RegraDeNegocioException("A data da jogatina é obrigatória");
        }
        if (dados.jogoId() != null) {
            var jogo = jogos.buscarPorId(dados.jogoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Jogo não encontrado"));
            if (verificarJogo && jogo.status() != StatusCatalogo.ATIVO) {
                throw new RegraDeNegocioException("O jogo precisa estar ativo no catálogo");
            }
            if (verificarJogo && !biblioteca.existe(dono, dados.jogoId())) {
                throw new RegraDeNegocioException("Adicione o jogo à sua biblioteca para registrar uma entrada no Journal");
            }
        }
    }
}
