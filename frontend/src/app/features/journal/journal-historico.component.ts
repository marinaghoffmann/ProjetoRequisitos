import { DatePipe } from '@angular/common';
import { Component, DestroyRef, ElementRef, inject, output, signal, viewChild } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { RouterLink } from '@angular/router';
import { finalize, Subscription } from 'rxjs';
import { EntradaJournal, JournalService, RevisaoJournal } from '../../core/api/journal.service';
import { Pagina } from '../../core/api/forum.service';
import { ErroApi } from '../../core/http/erro-api';

@Component({
  selector: 'app-journal-historico', imports: [DatePipe, RouterLink],
  templateUrl: './journal-historico.component.html', styleUrl: './journal-historico.component.scss',
})
export class JournalHistoricoComponent {
  private readonly api = inject(JournalService);
  private readonly destroyRef = inject(DestroyRef);
  private readonly dialogo = viewChild.required<ElementRef<HTMLDialogElement>>('dialogo');
  private consulta?: Subscription;
  readonly restaurado = output<void>();
  protected readonly entrada = signal<EntradaJournal | null>(null);
  protected readonly pagina = signal<Pagina<RevisaoJournal> | null>(null);
  protected readonly selecionada = signal<RevisaoJournal | null>(null);
  protected readonly atual = signal(0);
  protected readonly carregando = signal(false);
  protected readonly salvando = signal(false);
  protected readonly confirmar = signal(false);
  protected readonly erro = signal<string | null>(null);
  protected readonly sucesso = signal('');

  abrir(entrada: EntradaJournal): void {
    if (!entrada.editavel) return;
    this.entrada.set(entrada); this.pagina.set(null); this.selecionada.set(null);
    this.confirmar.set(false); this.sucesso.set(''); this.atual.set(0);
    this.dialogo().nativeElement.showModal(); this.carregar(1);
  }

  protected carregar(numero: number): void {
    const entrada = this.entrada(); if (!entrada) return;
    this.consulta?.unsubscribe(); this.carregando.set(true); this.erro.set(null); this.confirmar.set(false);
    this.consulta = this.api.historico(entrada.id, numero).pipe(takeUntilDestroyed(this.destroyRef),
      finalize(() => this.carregando.set(false))).subscribe({
      next: (pagina) => {
        this.pagina.set(pagina); this.selecionada.set(pagina.itens[0] ?? null);
        if (numero === 1) this.atual.set(pagina.itens[0]?.numero ?? 0);
      },
      error: (erro: ErroApi) => this.erro.set(erro.mensagem),
    });
  }

  protected selecionar(revisao: RevisaoJournal): void {
    this.selecionada.set(revisao); this.confirmar.set(false); this.erro.set(null); this.sucesso.set('');
  }

  protected restaurar(): void {
    const entrada = this.entrada(); const revisao = this.selecionada();
    if (!entrada || !revisao || this.salvando() || !this.confirmar()) return;
    this.salvando.set(true); this.erro.set(null); this.sucesso.set('');
    this.api.restaurar(entrada.id, revisao.numero).pipe(takeUntilDestroyed(this.destroyRef),
      finalize(() => this.salvando.set(false))).subscribe({
      next: (atualizada) => {
        this.entrada.set(atualizada); this.confirmar.set(false); this.carregar(1);
        this.sucesso.set('Versão restaurada como uma nova revisão. As imagens atuais foram mantidas.');
        this.restaurado.emit();
      },
      error: (erro: ErroApi) => this.erro.set(erro.mensagem),
    });
  }

  protected fechar(): void {
    if (this.salvando()) return;
    this.consulta?.unsubscribe(); this.dialogo().nativeElement.close();
  }
}
