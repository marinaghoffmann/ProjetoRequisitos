import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';

import { CadastroPrivilegiadoPage } from './cadastro-privilegiado.page';

describe('CadastroPrivilegiadoPage', () => {
  it('cria o desenvolvedor já vinculado em uma única requisição', () => {
    TestBed.configureTestingModule({
      imports: [CadastroPrivilegiadoPage],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])],
    });
    const http = TestBed.inject(HttpTestingController);
    const fixture = TestBed.createComponent(CadastroPrivilegiadoPage);
    fixture.detectChanges();

    http.expectOne('/api/catalogo/desenvolvedoras').flush([
      { id: 'dev-1', nome: 'Estúdio', ativa: true },
    ]);
    fixture.detectChanges();

    const input = (seletor: string, valor: string) => {
      const elemento = fixture.nativeElement.querySelector(seletor) as HTMLInputElement;
      elemento.value = valor;
      elemento.dispatchEvent(new Event('input', { bubbles: true }));
    };
    input('#nome', 'Conta Dev');
    input('#email', 'dev@example.com');
    input('#senha', 'senha-segura');
    const desenvolvedora = fixture.nativeElement.querySelector('#desenvolvedoraId') as HTMLSelectElement;
    desenvolvedora.value = 'dev-1';
    desenvolvedora.dispatchEvent(new Event('change', { bubbles: true }));
    fixture.detectChanges();

    fixture.nativeElement.querySelector('form').dispatchEvent(
      new Event('submit', { bubbles: true, cancelable: true }),
    );

    const requisicao = http.expectOne('/api/admin/usuarios');
    expect(requisicao.request.method).toBe('POST');
    expect(requisicao.request.body).toEqual({
      nome: 'Conta Dev',
      email: 'dev@example.com',
      senha: 'senha-segura',
      papel: 'DESENVOLVEDOR',
      desenvolvedoraId: 'dev-1',
    });
    requisicao.flush({
      id: 'user-1',
      nome: 'Conta Dev',
      email: 'dev@example.com',
      papel: 'DESENVOLVEDOR',
      desenvolvedoraId: 'dev-1',
    });
    http.expectNone('/api/usuarios/user-1/desenvolvedora');
    http.verify();
  });
});
