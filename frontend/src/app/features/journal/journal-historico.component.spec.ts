import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { EntradaJournal, RevisaoJournal } from '../../core/api/journal.service';
import { JournalHistoricoComponent } from './journal-historico.component';

describe('histórico textual do Journal', () => {
  const entrada: EntradaJournal = {
    id: 'entrada-1', jogoId: null, jogoTitulo: null, jogoCapaUrl: null, dataSessao: '2026-11-01T00:00:00Z',
    titulo: 'Sessão', texto: 'Texto atual', tags: [], anexos: [], contemSpoiler: false, mascarada: false,
    tipoOrigem: 'MANUAL', editavel: true, moderada: false,
  };
  const revisao = (numero: number): RevisaoJournal => ({
    entradaId: entrada.id, numero, autorId: 'dono', registradaEm: '2026-11-01T12:00:00Z', restauradaDe: null,
    jogoId: null, dataSessao: '2026-11-01', titulo: 'Sessão', texto: `Texto ${numero}`, tags: [], contemSpoiler: false,
  });

  beforeEach(() => TestBed.configureTestingModule({
    imports: [JournalHistoricoComponent],
    providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])],
  }));

  function abrir(itens: RevisaoJournal[]) {
    const fixture = TestBed.createComponent(JournalHistoricoComponent);
    fixture.detectChanges();
    // jsdom não implementa a camada modal nativa do navegador.
    fixture.nativeElement.querySelector('dialog').showModal = () => {};
    fixture.componentInstance.abrir(entrada);
    const http = TestBed.inject(HttpTestingController);
    http.expectOne(r => r.url.endsWith('/revisoes') && r.params.get('pagina') === '1')
      .flush({ itens, pagina: 1, tamanho: 20, totalItens: itens.length, totalPaginas: 1 });
    fixture.detectChanges();
    return { fixture, http };
  }

  it('exige confirmação e atualiza o histórico depois da restauração', () => {
    const { fixture, http } = abrir([revisao(2), revisao(1)]);
    const clicar = (texto: string) => {
      const botao = [...fixture.nativeElement.querySelectorAll('button')]
        .find((b: HTMLButtonElement) => b.textContent?.includes(texto)) as HTMLButtonElement;
      expect(botao).toBeTruthy(); botao.click(); fixture.detectChanges();
    };
    expect(fixture.nativeElement.textContent).not.toContain('Restaurar esta versão');
    clicar('Versão 1'); clicar('Restaurar esta versão');
    http.expectNone(r => r.method === 'POST');
    clicar('Confirmar restauração');
    http.expectOne('/api/journal/entradas/entrada-1/revisoes/1/restaurar').flush(entrada);
    http.expectOne(r => r.url.endsWith('/revisoes')).flush({
      itens: [{ ...revisao(3), restauradaDe: 1 }, revisao(2), revisao(1)],
      pagina: 1, tamanho: 20, totalItens: 3, totalPaginas: 1,
    });
    fixture.detectChanges();
    expect(fixture.nativeElement.textContent).toContain('Versão 3 (atual)');
    expect(fixture.nativeElement.textContent).toContain('Restauração da versão 1');
    expect(fixture.nativeElement.textContent).toContain('As imagens atuais foram mantidas');
    http.verify();
  });

  it('explica a ausência de histórico para anotações anteriores à implantação', () => {
    const { fixture, http } = abrir([]);
    expect(fixture.nativeElement.textContent).toContain('anotação é anterior ao histórico');
    expect(fixture.nativeElement.textContent).not.toContain('Restaurar esta versão');
    http.verify();
  });
});
