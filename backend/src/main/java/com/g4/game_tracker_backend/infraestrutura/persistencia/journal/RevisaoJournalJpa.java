package com.g4.game_tracker_backend.infraestrutura.persistencia.journal;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.hibernate.annotations.Immutable;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import com.g4.game_tracker_backend.dominio.journal.RevisaoJournal;

@Entity
@Immutable
@Table(name = "journal_revisoes", uniqueConstraints = @UniqueConstraint(
        name = "uk_journal_revisao_numero", columnNames = {"entrada_id", "numero"}))
class RevisaoJournalJpa {
    @Id private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "entrada_id", nullable = false) private EntradaDeJournalJpa entrada;
    @Column(nullable = false) private int numero;
    @Column(nullable = false) private UUID autorId;
    @Column(nullable = false) private Instant registradaEm;
    private Integer restauradaDe;
    private UUID jogoId;
    @Column(nullable = false) private LocalDate dataSessao;
    @Column(length = 120) private String titulo;
    @Column(nullable = false, length = 5000) private String texto;
    @Column(nullable = false) private boolean contemSpoiler;
    @ElementCollection
    @CollectionTable(name = "journal_revisao_tags", joinColumns = @JoinColumn(name = "revisao_id"))
    @OrderColumn(name = "posicao")
    @Column(name = "tag", nullable = false, length = 40)
    private List<String> tags = new ArrayList<>();

    protected RevisaoJournalJpa() { }
    RevisaoJournalJpa(RevisaoJournal r, EntradaDeJournalJpa entrada) {
        id = UUID.randomUUID(); this.entrada = entrada; numero = r.numero(); autorId = r.autorId();
        registradaEm = r.registradaEm(); restauradaDe = r.restauradaDe(); jogoId = r.jogoId();
        dataSessao = r.dataSessao(); titulo = r.titulo(); texto = r.texto(); contemSpoiler = r.contemSpoiler();
        tags.addAll(r.tags());
    }
    RevisaoJournal dominio(UUID entradaId) {
        return new RevisaoJournal(entradaId, numero, autorId, registradaEm, restauradaDe, jogoId,
                dataSessao, titulo, texto, tags, contemSpoiler);
    }
}
