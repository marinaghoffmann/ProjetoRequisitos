package com.g4.game_tracker_backend.dominio.journal;

import java.util.Optional;
import java.util.UUID;
import com.g4.game_tracker_backend.dominio.compartilhado.Pagina;

public interface RevisaoJournalRepositorio {
    void acrescentar(RevisaoJournal revisao);
    int ultimoNumero(UUID entradaId);
    Optional<RevisaoJournal> buscar(UUID entradaId, int numero);
    Pagina<RevisaoJournal> listar(UUID entradaId, int pagina, int tamanho);
    void excluirDaEntrada(UUID entradaId);
}
