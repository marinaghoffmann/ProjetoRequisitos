package com.g4.game_tracker_backend.bdd;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import javax.imageio.ImageIO;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import com.g4.game_tracker_backend.aplicacao.biblioteca.acervo.GarantirNaBiblioteca;
import com.g4.game_tracker_backend.aplicacao.journal.ConsultarJournal;
import com.g4.game_tracker_backend.aplicacao.journal.GerenciarJournal;
import com.g4.game_tracker_backend.aplicacao.journal.GerenciarJournal.DadosEntrada;
import com.g4.game_tracker_backend.dominio.biblioteca.acervo.BibliotecaRepositorio;
import com.g4.game_tracker_backend.dominio.journal.*;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

/** Exercita os casos de uso com persistência e transações reais. */
public class PassosHistoricoJournal {
    private final DadosDoCenario dados;
    private final ContextoDoCenario contexto;
    private final GerenciarJournal journal;
    private final ConsultarJournal consulta;
    private final RevisaoJournalRepositorio revisoes;
    private final EntradaDeJournalRepositorio entradas;
    private final BibliotecaRepositorio biblioteca;
    private final GarantirNaBiblioteca garantir;
    private final TransactionTemplate transacao;
    private final JdbcTemplate jdbc;
    private UUID id;
    private UUID jogo;
    private RevisaoJournal original;
    private List<UUID> anexosAtuais;

    public PassosHistoricoJournal(DadosDoCenario dados, ContextoDoCenario contexto, GerenciarJournal journal,
            ConsultarJournal consulta, RevisaoJournalRepositorio revisoes, EntradaDeJournalRepositorio entradas,
            BibliotecaRepositorio biblioteca, GarantirNaBiblioteca garantir, TransactionTemplate transacao,
            JdbcTemplate jdbc) {
        this.dados = dados; this.contexto = contexto; this.journal = journal; this.consulta = consulta;
        this.revisoes = revisoes; this.entradas = entradas; this.biblioteca = biblioteca;
        this.garantir = garantir; this.transacao = transacao; this.jdbc = jdbc;
    }

    @Dado("uma anotação versionada com jogo, tags e spoiler")
    public void preparar() {
        jogo = dados.jogo("Hades histórico").id();
        garantir.executar(dados.jogadorAtual().id(), jogo);
        id = journal.criar(new DadosEntrada(jogo, LocalDate.of(2026, 10, 1), "Primeira sessão",
                "Descobri o segredo", List.of("chefe", "lore"), true), List.of()).id();
        original = revisoes.buscar(id, 1).orElseThrow();
    }

    @Quando("todos os campos textuais da anotação são alterados")
    public void editar() {
        journal.editar(id, new DadosEntrada(null, LocalDate.of(2026, 10, 2), "Segunda sessão",
                "Explorei outra região", List.of("exploração"), false), null, List.of());
    }

    @Quando("o dono altera só o texto da anotação, mantendo o jogo")
    public void editarMantendoJogo() {
        journal.editar(id, new DadosEntrada(jogo, LocalDate.of(2026, 10, 1), "Primeira sessão",
                "Texto revisado", List.of("chefe", "lore"), true), null, List.of());
    }

    @Quando("o dono restaura a versão {int} da anotação")
    public void restaurar(int numero) { contexto.executar(() -> journal.restaurar(id, numero)); }

    @Entao("o histórico possui {int} versões e a primeira está intacta")
    public void versoes(int numero) {
        assertEquals(numero, journal.historico(id, 1, 20).totalItens());
        assertEquals(original, revisoes.buscar(id, 1).orElseThrow());
        assertThrows(UnsupportedOperationException.class, () -> original.tags().add("alteração"));
    }

    @Entao("a versão atual recupera os campos originais sem apagar a segunda versão")
    public void conferirRestauracao() {
        var atual = entradas.buscarPorId(id).orElseThrow();
        assertTrue(original.correspondeA(atual));
        var terceira = revisoes.buscar(id, 3).orElseThrow();
        assertEquals(1, terceira.restauradaDe());
        assertEquals(dados.jogadorAtual().id(), terceira.autorId());
        assertEquals("Explorei outra região", revisoes.buscar(id, 2).orElseThrow().texto());
        var publica = consulta.publica(atual.donoId(), id, false);
        assertTrue(publica.mascarada());
        assertNull(publica.texto());
    }

    @Quando("outra conta tenta {string} o histórico da anotação")
    public void outraConta(String acao) {
        dados.autenticar("visitante do histórico");
        contexto.executar(() -> {
            if (acao.equals("consultar")) journal.historico(id, 1, 20);
            else journal.restaurar(id, 1);
        });
    }

    @Quando("o dono troca as imagens da anotação e mantém o conteúdo textual")
    public void trocarImagens() throws Exception {
        journal.anexarImagem(id, imagem());
        var atual = entradas.buscarPorId(id).orElseThrow();
        journal.editar(id, dadosDe(atual), List.of(), List.of(imagem()));
        anexosAtuais = consulta.minha(id).anexos().stream().map(a -> a.id()).toList();
    }

    @Entao("a restauração conserva somente as imagens atuais")
    public void imagensAtuais() {
        assertEquals(anexosAtuais, consulta.minha(id).anexos().stream().map(a -> a.id()).toList());
        assertEquals(1L, jdbc.queryForObject("select count(*) from journal_anexos where entrada_id = ?", Long.class, id));
    }

    @Quando("o jogo da versão original sai da biblioteca do dono")
    public void removerJogo() { biblioteca.remover(dados.jogadorAtual().id(), jogo); }

    @Entao("a segunda versão permanece atual e não há nova revisão")
    public void recusadaSemAlteracao() {
        assertEquals(2, revisoes.ultimoNumero(id));
        assertTrue(revisoes.buscar(id, 2).orElseThrow().correspondeA(entradas.buscarPorId(id).orElseThrow()));
    }

    @Quando("a transação falha depois de restaurar a anotação")
    public void falhaTransacao() {
        assertThrows(IllegalStateException.class, () -> transacao.executeWithoutResult(status -> {
            journal.restaurar(id, 1);
            jdbc.execute("select 1");
            throw new IllegalStateException("Falha depois da restauração");
        }));
    }

    @Quando("o dono exclui a anotação versionada")
    public void excluir() { journal.excluir(id); }

    @Entao("as revisões e suas tags são excluídas junto com a anotação")
    public void exclusaoCompleta() {
        assertTrue(entradas.buscarPorId(id).isEmpty());
        assertEquals(0, revisoes.ultimoNumero(id));
        assertEquals(0L, jdbc.queryForObject("select count(*) from journal_revisao_tags t left join journal_revisoes r on r.id = t.revisao_id where r.id is null", Long.class));
    }

    @Dado("uma anotação anterior à implantação do histórico")
    public void legado() {
        var entrada = EntradaDeJournal.criarManual(dados.jogadorAtual().id(), null, Instant.now(),
                "Legado", "Texto anterior ao histórico", List.of("antiga"), false, Instant.now());
        id = entradas.salvar(entrada).id();
        var persistida = entradas.buscarPorId(id).orElseThrow();
        original = RevisaoJournal.registrar(persistida, 1, persistida.donoId(), persistida.atualizadaEm(), null);
        assertEquals(0, journal.historico(id, 1, 20).totalItens());
    }

    @Quando("o dono produz mais {int} revisões textuais")
    public void varias(int quantidade) {
        for (int n = 0; n < quantidade; n++) {
            journal.editar(id, new DadosEntrada(null, LocalDate.now(), "Sessão", "Revisão " + n,
                    List.of(), false), null, List.of());
        }
    }

    @Entao("o histórico tem páginas sem repetir ou perder revisões")
    public void paginacao() {
        var primeira = journal.historico(id, 1, 20);
        var segunda = journal.historico(id, 2, 20);
        assertEquals(21, primeira.totalItens());
        assertEquals(20, primeira.itens().size());
        assertEquals(21, primeira.itens().getFirst().numero());
        assertEquals(2, primeira.itens().getLast().numero());
        assertEquals(List.of(original), segunda.itens());
    }

    @Dado("uma entrada automática sem histórico manual")
    public void automatica() {
        var entrada = EntradaDeJournal.criarAutomatica(dados.jogadorAtual().id(), null,
                TipoEventoPlataforma.JOGO_ZERADO, UUID.randomUUID().toString(), "Jogo concluído", Instant.now(), Instant.now());
        id = entradas.salvar(entrada).id();
    }

    @Quando("o dono consulta o histórico manual dessa entrada")
    public void historico() { contexto.executar(() -> journal.historico(id, 1, 20)); }

    private static DadosEntrada dadosDe(EntradaDeJournal e) {
        return new DadosEntrada(e.jogoId(), e.dataSessao().atZone(java.time.ZoneOffset.UTC).toLocalDate(),
                e.titulo(), e.texto(), e.tags(), e.contemSpoiler());
    }

    private static ImagemDoJournal imagem() throws Exception {
        var imagem = new BufferedImage(32, 32, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < 32; x++) for (int y = 0; y < 32; y++) imagem.setRGB(x, y, (x * 131071) ^ (y * 7919));
        var bytes = new ByteArrayOutputStream();
        ImageIO.write(imagem, "png", bytes);
        return new ImagemDoJournal("histórico.png", "image/png", bytes.toByteArray());
    }
}
