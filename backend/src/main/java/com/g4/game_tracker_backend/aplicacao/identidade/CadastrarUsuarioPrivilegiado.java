package com.g4.game_tracker_backend.aplicacao.identidade;

import java.util.UUID;

import com.g4.game_tracker_backend.dominio.catalogo.Desenvolvedora;
import com.g4.game_tracker_backend.dominio.catalogo.DesenvolvedoraRepositorio;
import com.g4.game_tracker_backend.dominio.compartilhado.RecursoNaoEncontradoException;
import com.g4.game_tracker_backend.dominio.compartilhado.RegraDeNegocioException;
import com.g4.game_tracker_backend.dominio.identidade.Papel;
import com.g4.game_tracker_backend.dominio.identidade.Usuario;
import com.g4.game_tracker_backend.dominio.identidade.UsuarioRepositorio;
import com.g4.game_tracker_backend.aplicacao.compartilhado.CasoDeUso;
import com.g4.game_tracker_backend.aplicacao.compartilhado.Transacional;

@CasoDeUso
public class CadastrarUsuarioPrivilegiado {

    private final RegistrarUsuario registrarUsuario;
    private final UsuarioRepositorio usuarios;
    private final DesenvolvedoraRepositorio desenvolvedoras;
    private final VerificadorDeAcesso verificadorDeAcesso;

    public CadastrarUsuarioPrivilegiado(RegistrarUsuario registrarUsuario, UsuarioRepositorio usuarios,
            DesenvolvedoraRepositorio desenvolvedoras, VerificadorDeAcesso verificadorDeAcesso) {
        this.registrarUsuario = registrarUsuario;
        this.usuarios = usuarios;
        this.desenvolvedoras = desenvolvedoras;
        this.verificadorDeAcesso = verificadorDeAcesso;
    }

    @Transacional
    public Usuario executar(String nome, String email, String senha, Papel papel) {
        return executar(nome, email, senha, papel, null);
    }

    @Transacional
    public Usuario executar(String nome, String email, String senha, Papel papel, UUID desenvolvedoraId) {
        verificadorDeAcesso.exigirPapel(Papel.ADMINISTRADOR);
        if (papel != Papel.ADMINISTRADOR && papel != Papel.DESENVOLVEDOR) {
            throw new RegraDeNegocioException("Só é possível criar contas de administrador ou desenvolvedor");
        }
        Desenvolvedora desenvolvedora = null;
        if (desenvolvedoraId != null) {
            if (papel != Papel.DESENVOLVEDOR) {
                throw new RegraDeNegocioException("Apenas usuários desenvolvedores podem ser vinculados");
            }
            desenvolvedora = desenvolvedoras.buscarPorId(desenvolvedoraId)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Desenvolvedora não encontrada"));
            if (!desenvolvedora.ativa()) {
                throw new RegraDeNegocioException("A desenvolvedora precisa estar ativa");
            }
        }

        Usuario criado = registrarUsuario.executar(nome, email, senha);
        Usuario privilegiado = criado.comPapel(papel);
        if (desenvolvedora != null) {
            privilegiado = privilegiado.vincularDesenvolvedora(desenvolvedora.id());
        }
        return usuarios.salvar(privilegiado);
    }
}
