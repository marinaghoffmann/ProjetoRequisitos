package com.g4.game_tracker_backend.infraestrutura.persistencia.journal;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.g4.game_tracker_backend.dominio.compartilhado.Pagina;
import com.g4.game_tracker_backend.dominio.journal.RevisaoJournal;
import com.g4.game_tracker_backend.dominio.journal.RevisaoJournalRepositorio;
import jakarta.persistence.EntityManager;

@Repository
@Transactional(readOnly = true)
class RevisaoJournalRepositorioJpa implements RevisaoJournalRepositorio {
    private final EntityManager em;
    RevisaoJournalRepositorioJpa(EntityManager em) { this.em = em; }
    @Override @Transactional
    public void acrescentar(RevisaoJournal r) {
        em.persist(new RevisaoJournalJpa(r, em.getReference(EntradaDeJournalJpa.class, r.entradaId())));
    }
    @Override
    public int ultimoNumero(UUID id) {
        return em.createQuery("select coalesce(max(r.numero), 0) from RevisaoJournalJpa r where r.entrada.id = :id", Integer.class)
                .setParameter("id", id).getSingleResult();
    }
    @Override
    public Optional<RevisaoJournal> buscar(UUID id, int numero) {
        return em.createQuery("select r from RevisaoJournalJpa r where r.entrada.id = :id and r.numero = :numero", RevisaoJournalJpa.class)
                .setParameter("id", id).setParameter("numero", numero).getResultStream().findFirst().map(r -> r.dominio(id));
    }
    @Override
    public Pagina<RevisaoJournal> listar(UUID id, int pagina, int tamanho) {
        var itens = em.createQuery("select r from RevisaoJournalJpa r where r.entrada.id = :id order by r.numero desc", RevisaoJournalJpa.class)
                .setParameter("id", id).setFirstResult((pagina - 1) * tamanho).setMaxResults(tamanho)
                .getResultList().stream().map(r -> r.dominio(id)).toList();
        long total = em.createQuery("select count(r) from RevisaoJournalJpa r where r.entrada.id = :id", Long.class)
                .setParameter("id", id).getSingleResult();
        return new Pagina<>(itens, pagina, tamanho, total);
    }
    @Override @Transactional
    public void excluirDaEntrada(UUID id) {
        em.createQuery("select r from RevisaoJournalJpa r where r.entrada.id = :id", RevisaoJournalJpa.class)
                .setParameter("id", id).getResultList().forEach(em::remove);
    }
}
