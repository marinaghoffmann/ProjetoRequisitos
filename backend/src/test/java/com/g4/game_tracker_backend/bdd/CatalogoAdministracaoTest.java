package com.g4.game_tracker_backend.bdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.ActiveProfiles;

import com.g4.game_tracker_backend.aplicacao.catalogo.CadastrarGenero;
import com.g4.game_tracker_backend.aplicacao.catalogo.ExcluirGenero;
import com.g4.game_tracker_backend.aplicacao.identidade.CadastrarUsuarioPrivilegiado;
import com.g4.game_tracker_backend.dominio.catalogo.Desenvolvedora;
import com.g4.game_tracker_backend.dominio.catalogo.DesenvolvedoraRepositorio;
import com.g4.game_tracker_backend.dominio.catalogo.GeneroRepositorio;
import com.g4.game_tracker_backend.dominio.catalogo.Jogo;
import com.g4.game_tracker_backend.dominio.catalogo.JogoRepositorio;
import com.g4.game_tracker_backend.dominio.compartilhado.RegraDeNegocioException;
import com.g4.game_tracker_backend.dominio.identidade.Papel;
import com.g4.game_tracker_backend.dominio.identidade.Usuario;
import com.g4.game_tracker_backend.dominio.identidade.UsuarioRepositorio;

@SpringBootTest
@ActiveProfiles("test")
class CatalogoAdministracaoTest {

    @Autowired CadastrarGenero cadastrarGenero;
    @Autowired ExcluirGenero excluirGenero;
    @Autowired CadastrarUsuarioPrivilegiado cadastrarUsuarioPrivilegiado;
    @Autowired DesenvolvedoraRepositorio desenvolvedoras;
    @Autowired GeneroRepositorio generos;
    @Autowired JogoRepositorio jogos;
    @Autowired UsuarioRepositorio usuarios;

    @AfterEach
    void limparAutenticacao() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void excluiGeneroSemJogosAssociados() {
        autenticarAdministrador();
        var genero = cadastrarGenero.executar("Gênero " + UUID.randomUUID());

        excluirGenero.executar(genero.id());

        assertTrue(generos.buscarPorId(genero.id()).isEmpty());
    }

    @Test
    void impedeExcluirGeneroAssociadoAUmJogo() {
        autenticarAdministrador();
        var genero = cadastrarGenero.executar("Gênero " + UUID.randomUUID());
        var desenvolvedora = desenvolvedoras.salvar(
                Desenvolvedora.criar("Estúdio " + UUID.randomUUID(), null, null, null, null));
        jogos.salvar(Jogo.criarManual("Jogo " + UUID.randomUUID(), null, null,
                desenvolvedora.id(), Set.of(genero.id()), null, null, null));

        assertThrows(RegraDeNegocioException.class, () -> excluirGenero.executar(genero.id()));
        assertTrue(generos.buscarPorId(genero.id()).isPresent());
    }

    @Test
    void criaDesenvolvedorComEmpresaEmUmaOperacao() {
        autenticarAdministrador();
        var desenvolvedora = desenvolvedoras.salvar(
                Desenvolvedora.criar("Estúdio " + UUID.randomUUID(), null, null, null, null));
        String email = UUID.randomUUID() + "@teste.local";

        Usuario usuario = cadastrarUsuarioPrivilegiado.executar("Desenvolvedor", email, "senha12345",
                Papel.DESENVOLVEDOR, desenvolvedora.id());

        assertEquals(desenvolvedora.id(), usuario.desenvolvedoraId());
        assertEquals(desenvolvedora.id(),
                usuarios.buscarPorId(usuario.id()).orElseThrow().desenvolvedoraId());
    }

    private void autenticarAdministrador() {
        Usuario administrador = usuarios.salvar(Usuario.reconstituir(UUID.randomUUID(), "Admin",
                UUID.randomUUID() + "@teste.local", "hash", Papel.ADMINISTRADOR, true));
        SessaoDeTeste.autenticarComo(administrador);
    }
}
