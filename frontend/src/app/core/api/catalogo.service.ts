import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { forkJoin, map, Observable } from 'rxjs';

export interface Desenvolvedora {
  id: string;
  nome: string;
  biografia: string;
  site: string;
  redesSociais: string;
  pais: string;
  ativa: boolean;
}

export interface Genero {
  id: string;
  nome: string;
}

export interface CadastroJogo {
  titulo: string;
  tituloOriginal: string;
  resumo: string;
  /** Ignorado no cadastro manual: o backend usa a desenvolvedora vinculada ao desenvolvedor. */
  desenvolvedoraId: string | null;
  generosIds: string[];
  dataLancamento: string | null;
  capaUrl: string;
  trailerUrl: string;
  metadados: Record<string, string | number | boolean | string[]>;
}

/** Metadados gravados como JSON pelo cadastro manual; lidos em detalhe-jogo.page.ts. */
export interface MetadadosJogoManual {
  generoPrincipal: string;
  classificacaoIndicativa: string;
  plataformas: string[];
  modosJogo: string[];
  idiomasInterface: string[];
  precoSugerido: string;
  gratuito: boolean;
  tags: string[];
  publicadora: string;
  siteOficial: string;
  bannerUrl: string;
  galerias: string[];
}

export interface Jogo {
  id: string;
  titulo: string;
  tituloOriginal: string;
  slug: string;
  resumo: string;
  desenvolvedoraId: string;
  generosIds: string[];
  dataLancamento: string | null;
  capaUrl: string;
  trailerUrl: string;
  metadadosJson: string;
  origem: string;
  status: string;
}

export type OrigemJogo = 'API' | 'MANUAL_CRIADOR';
export type StatusCatalogo = 'ATIVO' | 'INATIVO';

export interface FiltroCatalogo {
  titulo?: string;
  generoId?: string;
  desenvolvedoraId?: string;
  origem?: OrigemJogo;
  status?: StatusCatalogo;
}

export interface Captura { miniatura: string; completa: string; }


export interface RemocaoJogo {
  id: string;
  titulo: string;
  exclusao: 'DEFINITIVA' | 'LOGICA';
}

@Injectable({ providedIn: 'root' })
export class CatalogoService {
  private readonly http = inject(HttpClient);

  listarDesenvolvedoras(): Observable<Desenvolvedora[]> {
    return this.http.get<Desenvolvedora[]>('/api/catalogo/desenvolvedoras');
  }

  listarGeneros(): Observable<Genero[]> {
    return this.http.get<Genero[]>('/api/catalogo/generos');
  }

  cadastrarJogo(dados: CadastroJogo): Observable<Jogo> {
    return this.http.post<Jogo>('/api/catalogo/jogos', dados);
  }

  buscarJogo(id: string): Observable<Jogo> {
    return this.http.get<Jogo>(`/api/catalogo/jogos/${id}`);
  }

  atualizarJogo(id: string, dados: CadastroJogo): Observable<Jogo> {
    return this.http.put<Jogo>(`/api/catalogo/jogos/${id}`, dados);
  }

  /** F-01 RN 3: DEFINITIVA quando o jogo não tem vínculos; LOGICA (fica INATIVO) quando tem. */
  excluirJogo(id: string): Observable<RemocaoJogo> {
    return this.http.delete<RemocaoJogo>(`/api/catalogo/jogos/${id}`);
  }

  importarSteam(termo: string): Observable<Jogo> {
    return this.http.post<Jogo>('/api/catalogo/jogos/importacao/steam', { termo });
  }

  atualizarDesenvolvedora(id: string, dados: Omit<Desenvolvedora, 'id' | 'nome' | 'ativa'>): Observable<Desenvolvedora> {
    return this.http.put<Desenvolvedora>(`/api/catalogo/desenvolvedoras/${id}`, dados);
  }

  excluirDesenvolvedora(id: string): Observable<Desenvolvedora> {
    return this.http.delete<Desenvolvedora>(`/api/catalogo/desenvolvedoras/${id}`);
  }

  enviarCapa(imagem: File): Observable<{ caminho: string }> {
    const dados = new FormData();
    dados.append('imagem', imagem);
    return this.http.post<{ caminho: string }>('/api/catalogo/imagens', dados);
  }

  enviarGaleria(imagens: File[]): Observable<string[]> {
    return forkJoin(imagens.map((imagem) => this.enviarCapa(imagem))).pipe(
      map((respostas) => respostas.map((resposta) => resposta.caminho)),
    );
  }

  capturas(id: string) {
    return this.http.get<Captura[]>(`/api/catalogo/jogos/${id}/capturas`);
  }

  /** F-01: sem status, a API devolve só os ATIVOS. */
  listarJogos(filtro: string | FiltroCatalogo = {}): Observable<Jogo[]> {
    const f: FiltroCatalogo = typeof filtro === 'string' ? { titulo: filtro } : filtro;
    let params = new HttpParams();
    for (const [chave, valor] of Object.entries(f)) {
      if (valor) params = params.set(chave, valor);
    }
    return this.http.get<Jogo[]>('/api/catalogo/jogos', { params });
  }

  cadastrarDesenvolvedora(dados: Omit<Desenvolvedora, 'id' | 'ativa'>): Observable<Desenvolvedora> {
    return this.http.post<Desenvolvedora>('/api/catalogo/desenvolvedoras', dados);
  }

  cadastrarGenero(nome: string): Observable<Genero> {
    return this.http.post<Genero>('/api/catalogo/generos', { nome });
  }

  excluirGenero(id: string): Observable<void> {
    return this.http.delete<void>(`/api/catalogo/generos/${id}`);
  }
}
