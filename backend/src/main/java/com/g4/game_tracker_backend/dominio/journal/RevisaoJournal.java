package com.g4.game_tracker_backend.dominio.journal;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Fotografia textual imutável de uma versão salva. Não conserva arquivos ou IDs de anexos. */
public record RevisaoJournal(UUID entradaId, int numero, UUID autorId, Instant registradaEm,
        Integer restauradaDe, UUID jogoId, LocalDate dataSessao, String titulo, String texto,
        List<String> tags, boolean contemSpoiler) {
    public RevisaoJournal {
        Objects.requireNonNull(entradaId);
        Objects.requireNonNull(autorId);
        Objects.requireNonNull(registradaEm);
        Objects.requireNonNull(dataSessao);
        Objects.requireNonNull(texto);
        if (numero < 1) throw new IllegalArgumentException("Número de revisão inválido");
        tags = List.copyOf(tags);
    }

    public static RevisaoJournal registrar(EntradaDeJournal entrada, int numero, UUID autor,
            Instant agora, Integer restauradaDe) {
        return new RevisaoJournal(entrada.id(), numero, autor, agora, restauradaDe, entrada.jogoId(),
                entrada.dataSessao().atZone(ZoneOffset.UTC).toLocalDate(), entrada.titulo(), entrada.texto(),
                entrada.tags(), entrada.contemSpoiler());
    }

    public boolean correspondeA(EntradaDeJournal entrada) {
        return Objects.equals(jogoId, entrada.jogoId())
                && dataSessao.equals(entrada.dataSessao().atZone(ZoneOffset.UTC).toLocalDate())
                && Objects.equals(titulo, entrada.titulo()) && texto.equals(entrada.texto())
                && tags.equals(entrada.tags()) && contemSpoiler == entrada.contemSpoiler();
    }
}
