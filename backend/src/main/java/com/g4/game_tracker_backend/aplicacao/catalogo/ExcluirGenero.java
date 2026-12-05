package com.g4.game_tracker_backend.aplicacao.catalogo;

import java.util.UUID;

import com.g4.game_tracker_backend.aplicacao.compartilhado.CasoDeUso;
import com.g4.game_tracker_backend.aplicacao.compartilhado.Transacional;
import com.g4.game_tracker_backend.aplicacao.identidade.VerificadorDeAcesso;
import com.g4.game_tracker_backend.dominio.catalogo.GeneroRepositorio;
import com.g4.game_tracker_backend.dominio.catalogo.JogoRepositorio;
import com.g4.game_tracker_backend.dominio.compartilhado.RecursoNaoEncontradoException;
import com.g4.game_tracker_backend.dominio.compartilhado.RegraDeNegocioException;
import com.g4.game_tracker_backend.dominio.identidade.Papel;

@CasoDeUso
public class ExcluirGenero {

    private final GeneroRepositorio generos;
    private final JogoRepositorio jogos;
    private final VerificadorDeAcesso verificadorDeAcesso;

    public ExcluirGenero(GeneroRepositorio generos, JogoRepositorio jogos,
            VerificadorDeAcesso verificadorDeAcesso) {
        this.generos = generos;
        this.jogos = jogos;
        this.verificadorDeAcesso = verificadorDeAcesso;
    }

    @Transacional
    public void executar(UUID id) {
        verificadorDeAcesso.exigirPapel(Papel.ADMINISTRADOR);
        generos.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Gênero não encontrado"));
        if (jogos.existeComGenero(id)) {
            throw new RegraDeNegocioException("Não é possível excluir um gênero associado a jogos");
        }
        generos.excluir(id);
    }
}
