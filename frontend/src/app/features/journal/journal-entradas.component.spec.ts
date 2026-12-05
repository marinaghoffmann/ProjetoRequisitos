import { provideHttpClient } from '@angular/common/http';
import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { of } from 'rxjs';
import { BibliotecaService } from '../../core/api/biblioteca.service';
import { EntradaJournal, JournalService } from '../../core/api/journal.service';
import { JournalEntradasComponent } from './journal-entradas.component';

describe('imagens na lateral do Journal', () => {
  function abrir(quantidade: number, mascarada = false) {
    const entrada: EntradaJournal = {
      id: 'entrada', jogoId: null, jogoTitulo: null, jogoCapaUrl: null,
      dataSessao: '2026-11-30T00:00:00Z', titulo: 'Sessão', texto: mascarada ? null : 'Meu relato',
      tags: [], anexos: Array.from({ length: quantidade }, (_, i) => ({
        id: `foto-${i}`, nomeArquivo: `foto-${i}.png`, tipoMidia: 'image/png', tamanho: 100,
      })), contemSpoiler: mascarada, mascarada, tipoOrigem: 'MANUAL', editavel: true, moderada: false,
    };
    TestBed.configureTestingModule({
      imports: [JournalEntradasComponent],
      providers: [provideHttpClient(), provideRouter([]),
        { provide: BibliotecaService, useValue: { listar: () => of([]) } },
        { provide: JournalService, useValue: {
          entradas: () => of({ itens: [entrada], pagina: 1, tamanho: 20, totalItens: 1, totalPaginas: 1 }),
          tags: () => of([]), imagemUrl: (_id: string, anexo: string) => `/teste/${anexo}.png`,
        } },
      ],
    });
    const fixture = TestBed.createComponent(JournalEntradasComponent);
    fixture.detectChanges();
    return fixture;
  }

  it('mostra o anexo só uma vez na lateral, com acesso à imagem completa', () => {
    const fixture = abrir(1);
    const card: HTMLElement = fixture.nativeElement.querySelector('.entrada');
    expect(card.querySelectorAll('img').length).toBe(1);
    expect(card.querySelector('.entrada__corpo img')).toBeNull();
    expect(card.querySelector('.entrada__imagem a')?.getAttribute('href')).toBe('/teste/foto-0.png');
    expect(card.querySelector('.entrada__galeria')).toBeNull();
  });

  it('permite percorrer os três anexos sem repetir imagens abaixo do texto', () => {
    const fixture = abrir(3);
    const card: HTMLElement = fixture.nativeElement.querySelector('.entrada');
    const imagem = () => card.querySelector('img')?.getAttribute('src');
    const proxima = card.querySelector('[aria-label="Próxima imagem"]') as HTMLButtonElement;
    expect(imagem()).toBe('/teste/foto-0.png');
    proxima.click(); fixture.detectChanges();
    expect(imagem()).toBe('/teste/foto-1.png');
    proxima.click(); fixture.detectChanges();
    expect(imagem()).toBe('/teste/foto-2.png');
    expect(card.querySelector('.entrada__galeria')?.textContent).toContain('3/3');
    proxima.click(); fixture.detectChanges();
    expect(imagem()).toBe('/teste/foto-0.png');
    (card.querySelector('[aria-label="Imagem anterior"]') as HTMLButtonElement).click();
    fixture.detectChanges();
    expect(imagem()).toBe('/teste/foto-2.png');
    expect(card.querySelectorAll('img').length).toBe(1);
  });

  it('não exibe os anexos nem a navegação enquanto o spoiler está mascarado', () => {
    const fixture = abrir(3, true);
    const card: HTMLElement = fixture.nativeElement.querySelector('.entrada');
    expect(card.querySelector('img')).toBeNull();
    expect(card.querySelector('.entrada__galeria')).toBeNull();
    expect(card.textContent).toContain('Clique para mostrar');
  });
});
