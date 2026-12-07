# Marina Hoffmann · Claude Code · 18/11/2026: entrega final: requisitos e frontend fiel ao protótipo

Exportação da sessão `feec3ac4` do Claude Code (VS Code), gerada a partir do histórico local. Mostra as mensagens da Marina e as respostas do Claude; as chamadas de ferramenta aparecem em uma linha, sem a saída. Horários de Brasília. Exportada durante a própria sessão, até o pedido desta exportação.

### Marina · 18/11 21:44

# Prompt: entrega final do Game Tracker (requisitos + frontend fiel ao protótipo)

> Cole tudo abaixo no Claude Code, aberto na raiz do repositório `ProjetoRequisitos`.
>
> **Antes de colar:** descompacte o `prototipo-telas.zip` em `entregaveis/prototipo/telas/`. São 27 capturas do protótipo do Figma Make, na ordem do fluxo, e são a referência visual da Parte B.
>
> O projeto PetCollar (`PetCollar-main/`) pode ficar ao lado, só para consulta.

---

## Contexto

O **Game Tracker** é um projeto em grupo da CESAR School, um "Letterboxd de jogos".

| Camada | Tecnologia |
|---|---|
| Backend | Java 21, Spring Boot 4, JPA, PostgreSQL/H2, Cucumber 7 e ArchUnit, em `backend/` |
| Frontend | Angular 21 com signals e control flow novo, em `frontend/` |
| Documentação | `entregaveis/` e `docs/` |

Já existe uma rodada de melhorias na branch `chore/elevar-entrega`. **Leia antes de tudo:**
- `docs/checklist-entrega.md`
- `docs/diagnostico.md`
- `docs/pendencias.md`
- `README.md`
- `CONTRIBUTING.md`

Este prompt tem duas partes:
- **Parte A:** fechar o que ainda falta dos requisitos do professor.
- **Parte B:** deixar o frontend Angular **fiel ao protótipo de alta fidelidade** do Figma Make.

## Requisitos do professor (fonte da verdade)

1. Todos os artefatos no GitHub. O repositório deve ser público, ou privado com acesso para **@profsauloaraujo**.
2. Java. Tecnologias sugeridas: Spring Boot, JPA, Angular ou Vaadin.
3. Artefatos:
   - descrição do domínio com a linguagem onipresente;
   - mapa de histórias do usuário;
   - protótipos de alta fidelidade;
   - modelo dos subdomínios no Context Mapper (`.cml`);
   - cenários BDD;
   - automação dos cenários com Cucumber.
4. DDD nos níveis preliminar, estratégico, tático e operacional, e arquitetura limpa.
5. **4 ou mais** padrões dentre Iterator, Decorator, Observer, Proxy, Strategy e Template Method.
6. Persistência com mapeamento objeto-relacional.
7. Camada de apresentação web.
8. IA: declaração de não uso ou, caso contrário, as interações com as IAs.

## Estado atual (confirme rodando os builds antes de mexer)

**Já cumprido:**
- **Padrões de projeto:** Strategy (×2), Observer, Proxy, Template Method (×2) e Decorator, todos em código e testados. São 5 dos 6 padrões; falta o Iterator.
- **Arquitetura:** `ArquiteturaTest` com as regras de camada.
- **Infraestrutura:** `docker compose up --build` sobe banco, API e frontend.
- **Entregáveis:** CML sem erros, README reorganizado e `entregaveis/` na estrutura certa.
- **Segredos:** removidos do repositório.

**Ainda falta:**
- **F-01:** 2 cenários com `@pendente`, da RN 3 (exclusão definitiva quando o jogo não tem vínculos, lógica quando tem). Ver P4 em `pendencias.md`.
- **F-06 Wishlist:** o backend já existe (domínio, casos de uso e `WishlistController` em `/api/perfis/me/wishlist`). Faltam:
  - os steps do Cucumber;
  - tirar o `@pendente`;
  - a **tela**: o item "Wishlist" do menu está desabilitado.
- **F-07 Currently Playing:**
  - faltam os steps e tirar o `@pendente`;
  - a RN 3 pede data **e hora** de início, mas o código guarda só a data (P3).
- **Iterator:** não existe. Seria o 6º padrão, um por integrante.
- **Aplicação sem Spring:** só F-19 e F-20 foram migradas. Os outros contextos ainda usam `@Service` e `@Transactional`.
- **Frontend:** está com os tokens do protótipo, mas a estrutura das telas diverge bastante (detalhado na Parte B).
  - Não existem as telas de Descobrir, Wishlist, Estatísticas da comunidade e Busca.
- **`TODO(grupo)`:**
  - acesso do professor ao repositório;
  - publicar o Figma Make;
  - trocar os segredos;
  - interações de IA de cada integrante;
  - regerar o PDF do domínio;
  - slides.

## Como trabalhar

- **Não reescreva o projeto.** Evolua em passos pequenos, um commit por tarefa lógica, no padrão `tipo(escopo): descrição`.
  - Trabalhe na branch `chore/entrega-final`, criada a partir da `chore/elevar-entrega` (ou da `main`, se ela já tiver sido mesclada).
- O projeto é em grupo. Ao mexer em telas ou código de outro integrante, **preserve o comportamento e as regras de negócio**: só mude estrutura e visual.
  - O responsável por cada funcionalidade está na matriz do `checklist-entrega.md`.
- Rode `./mvnw verify` (em `backend/`) e `npm test` e `npm run build` (em `frontend/`):
  - antes de começar;
  - ao fim de cada fase.
  - Nunca deixe uma fase com o build vermelho.
- Português e linguagem onipresente em tudo: código, textos de tela e mensagens.
- Não invente regras de negócio. A fonte é `entregaveis/historias/historias_game_tracker.txt` e os `.feature`. Dúvida vira linha em `docs/pendencias.md`.
- **Não invente dados.** Se o protótipo mostra algo que a API não fornece, use o dado real ou omita o elemento, e registre em `docs/front-paridade.md`. Não deixe números fixos no código. Exemplos do protótipo:
  - "38h" de duração;
  - "Desafio do mês";
  - curtidas em reviews.
- Atualize o `docs/checklist-entrega.md` ao fim de cada fase.

---

# PARTE A: requisitos pendentes

## A1. BDD sem nenhum `@pendente`

- **F-06 Wishlist:** crie os `PassosWishlist` seguindo o padrão de `PassosInfraestrutura` e `PassosComuns`:
  - chamadas por `contexto.executar(...)`;
  - mensagem conferida pelo step comum;
  - nenhuma outra `@CucumberContextConfiguration`.

  Depois tire o `@pendente` e faça os 6 cenários passarem.
- **F-07 Currently Playing:** troque o início da jogatina de `LocalDate` para `LocalDateTime` (domínio, JPA, DTO e tela). Isso resolve a P3 (`Instant` também serve, se for o padrão do projeto).
  - Se o Postgres precisar de ajuste de coluna, acrescente-o em `backend/src/main/resources/db/ajustes-postgresql.sql`, como os ajustes anteriores.
  - Depois crie os steps, tire o `@pendente` e faça os cenários passarem.
- **F-01 RN 3:** implemente a exclusão **definitiva** quando o jogo não tem vínculos (reviews, journal, listas, wishlist, conclusões, anúncios) e a **lógica** quando tem.
  - Consulte os vínculos por portas no domínio. O catálogo não pode depender dos outros contextos: respeite a regra `catalogoNaoDependeDosLancamentos` e crie uma regra equivalente, se precisar.
  - Depois tire os 2 `@pendente`.
- Ao final, `grep -r "@pendente" backend/src/test/resources/features` deve voltar vazio. Atualize a matriz do checklist e a seção de testes do README, que ainda cita `@pendente`.

## A2. 6º padrão: Iterator

Implemente um Iterator **real**, que resolva um problema do domínio, com teste unitário e cobertura nos cenários. Opções, escolha a mais natural depois de ler o código:
- **Respostas encadeadas do fórum (F-13):** um `IteradorDeRespostas` que percorre a árvore de respostas em profundidade (pai antes dos filhos, na ordem de publicação) sem expor a estrutura interna do `TopicoDeForum`. É usado para montar a resposta da API e para a moderação percorrer a árvore. O CML já prevê algo nesse sentido.
- **Timeline unificada (F-16):** um iterador que intercala, por data, as entradas manuais e automáticas vindas de fontes diferentes, sem materializar tudo em memória.

Registre o padrão na tabela "Padrões de projeto" do README e na seção 3 do checklist, com o responsável `TODO(grupo)`.

## A3. Arquitetura limpa: terminar a migração da aplicação

Para cada contexto que ainda usa Spring em `aplicacao/**`, siga o modelo já feito em negociação e pedidos:
- portas `ExecutorDeTransacao` e `PublicadorDeEventos`;
- beans em `infraestrutura/configuracao/XxxConfig`;
- o pacote acrescentado à regra `aplicacaoMigradaNaoDependeDoSpring`.

Comece pelos contextos de menor risco. **Pare** se uma migração quebrar o comportamento de outro integrante e não houver um teste que a garanta. Nesse caso, registre no checklist o que ficou faltando. O objetivo ideal é remover a lista de pacotes da regra e aplicá-la a `..aplicacao..` inteiro.

## A4. Endpoints que a Parte B precisa

Crie só o que não existir. Cada um precisa de caso de uso e teste:
- **Estatísticas de todos os jogos (F-17):** `GET /api/estatisticas?visibilidade=TODOS|PUBLICAS|OCULTAS`. Para cada jogo, devolve:
  - número de avaliações e média;
  - conclusões (total e %);
  - wishlists (total e %);
  - negociações (total e valor);
  - se é pública (mínimo de 3 reviews, RN existente).
- **Busca global:** `GET /api/busca?termo=` com jogos e listas públicas, e pessoas se houver uma consulta de usuários pública. Ou, se fizer mais sentido, componha no frontend com os endpoints que já existem. Não exponha dados privados.
- **Contadores do menu:** o menu mostra totais de "Em andamento", "Wishlist" e "Zerados". Use os endpoints existentes ou um `GET /api/perfis/me/resumo`.

## A5. Documentação

- Atualize o checklist, a matriz e o README.
- Mova para `docs/api.md` as seções de endpoints que ainda estão no fim do README (F-12, F-13, F-14).
- Regere `entregaveis/dominio/descricao_do_dominio.pdf` a partir do `.md`, com `pandoc` ou outra ferramenta disponível. Se não houver ferramenta, deixe como `TODO(grupo)`.
- Para as pendências P5 (Steam × IGDB/RAWG) e P7 (imagens no fórum), proponha um texto para o glossário e a história, mas deixe a decisão como `TODO(grupo)`.

---

# PARTE B: frontend fiel ao protótipo

## Referências

- **Capturas:** `entregaveis/prototipo/telas/01-inicio-topo.jpg` … `27-busca.jpg`, em 1440 px de largura. São a **referência principal**. Abra cada imagem antes de mexer na tela correspondente.
- **Protótipo vivo:** o link do Figma Make em `entregaveis/prototipo/prototipo.md`. Use para tirar dúvidas de interação, estados, modais e responsividade.
- **Código do protótipo (opcional):** se existir `entregaveis/prototipo/codigo/` (exportado do Figma Make), use o `index.css` dele como fonte exata de medidas, espaçamentos e classes. A tabela de tokens já está em `frontend/src/styles.scss` e bate com a do protótipo: **não mude os tokens**, mude a estrutura das telas e componentes.

## Método

1. Rode o backend (perfil `h2`) e o frontend, e entre com uma conta de teste.
2. Para cada tela da tabela B3:
   - capture a tela Angular em 1440×900 com o Playwright;
   - compare com a captura do protótipo;
   - liste as diferenças;
   - implemente;
   - capture de novo.
3. Registre em `docs/front-paridade.md` uma tabela com: tela, captura do protótipo, rota Angular, status (igual / adaptado / pendente) e as diferenças que ficaram, com justificativa. Uma justificativa típica: "a API não fornece X".
4. Fidelidade é de **layout, hierarquia, componentes, textos e estados**. Não copie defeitos do protótipo. Por exemplo, nas reviews do detalhe do jogo o avatar aparece achatado como elipse: no Angular ele é circular.

## B1. Shell global (vale para todas as telas)

**Menu lateral** (236 px, como já está). A ordem e o conteúdo devem ficar iguais ao protótipo:
- **Navegação:** Início, Descobrir, Jogos, Listas, Journal, Comunidade (com o badge de novidades), Marketplace, Mensagens (com o badge de não lidas) e Estatísticas.
- **"MINHA BIBLIOTECA":** Em andamento (ponto verde + total), Wishlist (coração + total), Zerados (check + total) e Timeline.
- **Itens por papel**, abaixo da biblioteca:
  - "Gerenciar catálogo" para DESENVOLVEDOR e ADMINISTRADOR (cadastro e edição de jogos da F-01);
  - "Moderação" para MODERADOR e ADMINISTRADOR.
- **No rodapé:** o chip do usuário (avatar, nome, papel e menu "⋯", como já existe).
- **Remova do menu "Lançamentos" e "Notificações".** No protótipo, Lançamentos é acessado por "Em breve → Todos" na Início, e Notificações pelo sino da barra superior. As rotas continuam existindo.
- **Nenhum item desabilitado ("Em breve"):** Descobrir, Wishlist e Estatísticas viram telas reais (B3).

**Barra superior fixa em todas as telas**, não só na Início e no Perfil (capturas 01 e 05):
- **Busca:** placeholder "Buscar jogos, pessoas e listas...", com a dica `⌘ K`. O atalho Ctrl/⌘+K foca a busca e o Enter leva para `/busca?termo=`.
- **Sino:** com um ponto de não lidas, abre `/notificacoes`.
- **Botão primário "+ Registrar":** abre o modal "Nova entrada no Journal" (captura 15) de qualquer tela. É a F-15, com as mesmas regras do editor que já existe; reaproveite o `journal-editor.component`.
- **Visitante:** os botões "Entrar" e "Criar conta" no lugar do "+ Registrar", com o mesmo estilo.
- **Saudação:** troque o "Olá, Fulano + Sair" da Início pelo padrão acima. O "Sair" fica no menu do chip do usuário.

**Cabeçalho de página** (um componente compartilhado em `src/app/shared/`, por exemplo `<gt-cabecalho-pagina>`):
- eyebrow opcional: acento, 10 px, peso 800, `letter-spacing` de 1,4 px, com o traço de 18 px antes;
- título em Space Grotesk, `clamp(28px, 3.4vw, 44px)`, `letter-spacing` de -1,8 px;
- subtítulo muted de 12 px;
- ação primária alinhada à direita, na altura do título.

**Larguras:**
- página larga, com gutter lateral e topo de 48 px;
- variante estreita (~850 px, centralizada) para Journal, Timeline, Zerados, Notificações, Tópico e Pedidos.

**Navegação de volta:**
- Remova os links "← Game Tracker", "← Anúncios" e "← Lançamentos" do topo das páginas principais.
- Use "← Voltar a…" **apenas** em páginas de detalhe: "← Voltar ao marketplace" no anúncio e "← Voltar à comunidade" no tópico.

**Componentes compartilhados** em `src/app/shared/`. Reaproveite-os em todas as telas e remova os estilos duplicados das páginas:
- **Chips de filtro:** pílula de raio 20 px. O ativo tem fundo de acento e texto escuro. **Filtram na hora**, sem os botões "Buscar", "Filtrar" e "Limpar".
- **Linha de filtros com rótulo inline**, como `Origem [select]  Jogo [select]  Tag [select]  De [data]  Até [data]` (captura 13).
- **Abas sublinhadas:** texto, com o ativo sublinhado no acento (capturas 06 e 24).
- **Card de jogo (pôster):** capa 3:4 com:
  - gênero no canto inferior esquerdo;
  - ★ nota no canto inferior direito (ou "—");
  - coração da wishlist no canto superior direito;
  - abaixo, título em negrito e "ano · plataforma".

  **Sem resumo no card.** Quando o jogo não tem capa, use o gradiente que já existe na Início, não o bloco "GT".
- **Linha de biblioteca:** capa ~72 px arredondada, título, meta pequena, chips cinza, ações à direita (botão contornado e ação em texto, ou "Excluir" com fundo vermelho translúcido). Usada em Em andamento, Wishlist e Zerados.
- **Badges de status:**
  - contornado no acento: Aberto, Ativo, Pública;
  - contornado em vermelho: Oculta;
  - preenchido escuro: Encerrado.
- **Estados:**
  - vazio, com ícone, título, texto e CTA;
  - carregando, com skeleton dos cards e linhas;
  - erro, com a mensagem do `ErroApi`;
  - toast de sucesso no canto inferior;
  - modal de confirmação para ações destrutivas.

**Responsivo**, como no protótipo:
- abaixo de 1000 px, o menu vira uma coluna de ícones de 76 px;
- abaixo de 700 px, o menu some, aparece uma barra de navegação inferior fixa (Início, Descobrir, Jogos, Listas, Perfil) e as grades caem para 2 colunas.

## B2. Regras de fidelidade

- Os textos visíveis seguem o protótipo (títulos, subtítulos, rótulos e botões), exceto quando contradizem a RN. Nesse caso vale a RN, e você registra a diferença no `front-paridade.md`.
- Ícones no mesmo estilo de traço fino (stroke de 1,7) que o menu já usa.
- Não mude regras, validações nem chamadas de API das funcionalidades. Mude a apresentação. Quando a tela nova pedir um dado que não existe, use a A4 ou omita o elemento.

## B3. Tela a tela

| Captura | Tela / rota | O que mudar no Angular |
|---|---|---|
| 01–03 | Início `/inicio` | Já está próxima. Ajustes: barra superior padrão (B1); seção "Da sua comunidade" com os cards de atividade da timeline pública; coluna "Em breve" com caixa de data (dia grande no acento + mês), miniatura, título e "gênero · plataformas", ligada a `/lancamentos` pelo "Todos >". "Desafio do mês" só se houver dado real; senão, omita. |
| 04 | **Descobrir** `/descobrir` (nova) | Eyebrow "CATÁLOGO CURADO", título "Descubra seu próximo jogo", subtítulo do protótipo, chips (Todos + gêneros + plataformas), ordenação "Melhor avaliados ↓" à direita e grade de pôsteres de 5–6 colunas. Usa o catálogo e as estatísticas existentes. |
| 05 | Jogos `/catalogo` | Mesma estrutura da Descobrir, com o título "Todos os jogos". Troque o campo "Buscar jogo" + botão e os cards com resumo pela grade de pôsteres. Os filtros da F-01 (gênero, desenvolvedora, origem API/Criador, status para admin) viram chips e selects inline. "Cadastrar jogo" fica como ação no cabeçalho para quem pode. |
| 06 | Detalhe do jogo `/catalogo/:id` (topo) | Hero de largura total com a capa desfocada ao fundo e um gradiente escuro. Capa à esquerda (~180 px). Eyebrow "GÊNERO · PLATAFORMAS". Título grande. "ano · desenvolvedora". Resumo. Bloco de nota: número grande, estrelas, total de avaliações e barras de distribuição. Ações: primário "Jogar agora" / "✓ Em andamento" com o select de progresso ao lado quando marcado (F-07), Wishlist, Marcar zerado, Favorito e o botão-ícone "adicionar à lista". Abas sublinhadas: Visão geral, Reviews, Journal, Listas, Fórum. Remova o "← Catálogo" e o card "Ficha técnica" separado; os metadados vão para a linha "ano · desenvolvedora". |
| 07 | Detalhe: reviews e ficha | Duas colunas. **Esquerda:** "O que estão dizendo" + "Escrever review >" e os cards de review (avatar circular, nome, @usuário, ★ nota à direita, texto, linha de ações ♡ / Responder / Denunciar). **Direita:** card "NOTAS POR CATEGORIA" com barras no acento e valor de 2 casas, e card "FICHA DA COMUNIDADE" (média geral, avaliações, conclusões, na wishlist, marketplace, "Atualizada…"), com o estado "dados insuficientes" abaixo de 3 reviews (F-17). |
| 08 | Detalhe: similares | "Jogos similares", subtítulo "Ordenados por relevância…", filtro "Avaliação da comunidade", link "Central de feedback >" (admin) e grade de pôsteres. Embaixo de cada pôster: "NN% relevante" no acento, o motivo ("mesmo gênero · 2 tags em comum…"), o selo "Rebaixada pela comunidade" quando houver e os botões "Útil · n" e "Não relevante · n" (F-10). |
| 09 | Listas `/biblioteca/listas` | Título "Minhas listas" (ou "Listas da comunidade" se houver listagem pública), subtítulo e "+ Criar lista" no cabeçalho, abrindo um **modal**: o formulário inline sai. Cards em 2 colunas com o leque de até 4 capas sobrepostas, título, avatar + "por Fulano", "N jogos", descrição e "▸ Ver jogos" expansível. As regras da F-04 continuam (nome único, limite de 100, nota por item). |
| 10 | **Wishlist** `/biblioteca/wishlist` (nova) | "Minha wishlist", "Jogos que você quer conhecer". Linhas de biblioteca com capa, título, "ano · gênero · plataformas", chips, ★ média à direita e "Remover". Acrescente o seletor de **prioridade Alta/Média/Baixa** (F-06, padrão Média) no mesmo estilo, com a lista ordenada por prioridade. Também acessível pelo coração dos pôsteres e do detalhe. |
| 11 | Em andamento `/biblioteca/jogando-agora` | "Em andamento", "N de 5 espaços usados". Linhas com capa, título, "ano · gênero · iniciado em 06 de nov., 21:35" (data **e hora**, A1), select de progresso, "✓ Concluir" contornado e "Remover" em texto. Mantenha o modal de substituição no 6º jogo. |
| 12 | Zerados `/biblioteca/zerados` | Largura estreita. "Registros de zerado", "N conclusões em M jogos", "+ Novo registro", select "Todos os jogos" e linhas com capa, título, "dd/mm/aaaa · plataforma · NNh", chips "1x zerado" e "100% / Platina", "Editar" em texto e "Excluir" com fundo vermelho translúcido. |
| 13, 14 | Journal `/journal` e Timeline `/timeline` | Largura estreita. Cabeçalho com "Nova entrada". Linha de filtros inline (Origem, Jogo, Tag, De, Até) aplicados na hora. **Linha do tempo vertical** com um ponto no acento e a data ("18 de nov. de 2026") por grupo. Cards com imagem à esquerda e, à direita, "Jogo · ano", título, texto, tags `#tag` e as ações Editar/Excluir (entradas automáticas sem Editar, F-16). Spoiler oculto até o clique (decorator que já existe). |
| 15 | Modal "Nova entrada no Journal" | Campos: Jogo (opcional), Data da jogatina, Título, "O que aconteceu?", "Tags (separadas por vírgula)" com o contador "0 de 5 tags", "Imagens da sessão (0/3)" com a dica ".png, .jpg ou .webp · até 2 MB cada" e o checkbox "Contém spoilers (fica oculto até o leitor clicar)". O mesmo modal do "+ Registrar". |
| 16 | Comunidade `/forum` | Já está próxima. Confira chips, linhas e cards laterais contra a captura. Remova o texto "Mostrando −19–0 de 3", que é um bug de paginação. |
| 17 | Tópico `/forum/:id` | "← Voltar à comunidade", eyebrow "Categoria · Jogo" + badge de status, título grande e a linha do autor. Posts em card com a coluna esquerda (avatar, nome, papel) e o conteúdo à direita, com as ações (♡, Editar, Excluir tópico, select de status para o autor ou moderador). Respostas encadeadas recuadas. Editor com a barra B / I / `</>` / “” / • Lista. |
| 18 | Lançamentos `/lancamentos` | Já está próxima. Linhas com borda esquerda no acento, capa, título, "gênero · plataformas · data", chips ("Faltam 2h 20min", "Em breve", "N interessados"), a linha de status do alerta no acento e o botão "✓ Alerta ativo" à direita. |
| 19, 20 | Marketplace `/marketplace` | **Hero:** eyebrow "COMPRA E VENDA ENTRE PLAYERS", "Dê uma nova vida aos seus jogos.", subtítulo e "+ Criar anúncio", com o box "Compra protegida" à direita. Abaixo, o chip "Jogos" e o link "Meus pedidos" à direita. **"Anúncios da comunidade"** com a **linha de filtros inline** (Jogo, Preço de/até, Estado, Tipo, Região), sem o formulário em caixa nem Buscar/Limpar. **Cards em 4 colunas:** foto com o badge do estado no canto, título, preço grande, "Venda · Cidade, UF · por @usuário", "Conversar" em texto e "Comprar" em largura total (oculto quando o tipo é só Troca ou o anúncio é seu). "Meus anúncios" vai para o menu do usuário e para o "Meus pedidos". |
| 21 | Anúncio `/marketplace/:id` | "← Voltar ao marketplace". Galeria grande à esquerda. Coluna direita: eyebrow "USADO · AMBOS", título, preço grande, "aceita venda ou troca", badge "Ativo", linha do vendedor (avatar, @usuário, "★ 4,8 (31 negociações)" vindo da F-21, botão "Conversar"), descrição, box "Proteção GameTrack" com o escudo e o texto da custódia, "Comprar agora" (acento, largura total, ícone de carrinho), "Fazer proposta" (escuro, largura total) e "Denunciar anúncio" pequeno. |
| 22 | Checkout | Visual do modal "Checkout protegido": linha do produto (miniatura, "Vendido por @x · compra direta", preço à direita), Destinatário, CEP/Cidade, Rua/Número, Complemento/UF e Frete; depois o pagamento (Cartão/PIX/Carteira, F-20). Abra como modal sobre o anúncio. A rota `/marketplace/checkout` pode continuar para link direto, renderizando o mesmo componente. |
| 23 | Mensagens `/marketplace/mensagens` | **Duas colunas na mesma tela**. Esquerda: lista de conversas (avatar, "Nome · Jogo", prévia, horário, não lidas). Direita: cabeçalho (avatar, nome, "@usuário · você é comprador/vendedor"), faixa do anúncio (miniatura, status, título, preço), bolhas (as suas à direita, contornadas; as do outro à esquerda) e o compositor com proposta. Junte `mensagens.page` e `conversa.page` em uma rota com filho `:id`. Abaixo de 700 px, mostre uma coluna por vez. |
| 24 | Meus pedidos `/marketplace/pedidos` | Largura estreita. Subtítulo com "Saldo da carteira: R$ …". Abas sublinhadas: Compras, Vendas, Concluídos, Reputação. Card do pedido: eyebrow do status, "Pedido #… · venda de @x" à direita, produto, "Produto R$ · Frete R$ · forma", total grande e **stepper horizontal** (Pagamento protegido → Envio → Entrega/Concluído) com os pontos no acento. Box de detalhes (pagamento, entrega, endereço, rastreio, datas) e o botão "Avaliar" (F-21) quando cabível. |
| 25 | **Estatísticas** `/estatisticas` (nova, F-17) | "Estatísticas da comunidade" e o subtítulo explicando o recálculo por evento, 2 casas e o mínimo de 3 avaliações. Chips Todos/Públicos/Ocultos. Tabela com JOGO (link + gênero), AVALIAÇÕES, MÉDIA (★), CONCLUSÕES ("n · %"), WISHLISTS ("n · %"), NEGOCIAÇÕES ("n · R$") e VISIBILIDADE (badge Pública/Oculta). Usa o endpoint da A4. |
| 26 | Notificações `/notificacoes` | Largura estreita. "Marcar como lidas" à direita. Linhas com avatar ou ícone, texto em negrito, horário, ponto de não lida no acento e chevron. Remova o "← Lançamentos". |
| 27 | **Busca** `/busca` (nova) | "Busque no GameTrack", "Encontre jogos, listas, reviews e pessoas." Sem termo, mostra "Buscas em alta" (atalhos para filtros reais do catálogo). Com termo, mostra os resultados agrupados por tipo (A4). |
| — | Perfil, Login/Cadastro, Moderação, Cadastro/Edição de jogo, Formulário de anúncio, Meus anúncios | Sem captura no pacote: confira no protótipo vivo. Aplique o shell, o cabeçalho, os componentes e os estados da B1, e o mesmo padrão de formulário do modal da captura 15 (rótulo pequeno acima, campo escuro, borda sutil). |

## B4. Testes do frontend

- Atualize os testes do Vitest das telas alteradas e crie testes para as telas novas (Descobrir, Wishlist, Estatísticas e Busca) e para os componentes compartilhados (chips, card de pôster, cabeçalho).
- `npm test` e `npm run build` verdes, sem avisos novos de budget.
- Salve as capturas finais do Angular em `docs/front-paridade/` para comparar com `entregaveis/prototipo/telas/`.

---

## Critério de pronto

- `./mvnw verify` verde, com **zero** `@pendente` e todos os cenários executados (relatório em `backend/target/cucumber-relatorio.html`).
- `npm test` e `npm run build` verdes.
- `docker compose up --build` sobe tudo e os fluxos principais funcionam no navegador.
- 6 padrões distintos documentados e testados, incluindo o Iterator.
- ArchUnit verde, com a regra da aplicação sem Spring abrangendo o máximo de contextos possível. O que faltar fica explicado no checklist.
- Todas as telas da tabela B3 com status "igual" ou "adaptado (justificado)" no `docs/front-paridade.md`. Nenhum item de menu desabilitado.
- `docs/checklist-entrega.md` atualizado, e o que depende de pessoas fica como `TODO(grupo)`:
  - acesso do @profsauloaraujo;
  - Figma publicado;
  - segredos trocados;
  - interações de IA;
  - slides.

Ao terminar, me entregue:
- o resumo por fase;
- a lista do que ficou como `TODO(grupo)`;
- as diferenças de protótipo que ficaram, com o motivo;
- os riscos encontrados.

### Claude · 18/11 21:44

Vou começar lendo o estado do repositório e os documentos indicados.
`[ferramenta: Bash — Inspect branches, repo layout and docs]`  `[ferramenta: Bash — Check merge status and locate the prototype zip]`  `[ferramenta: Bash — Search the Mac for the prototype screenshots zip]`

### Claude · 18/11 21:44

As capturas do protótipo (`prototipo-telas.zip`) não estão no disco. Vou seguir com a Parte A e fazer a Parte B pela descrição detalhada do prompt, registrando isso. Agora os documentos de base:
`[ferramenta: Bash — Read checklist and pending items docs]`  `[ferramenta: Bash — List pending scenarios and backend layout]`  `[ferramenta: Bash — Show backend package tree]`  `[ferramenta: Bash — Read the diagnostic document]`

### Claude · 18/11 21:45

Base: `chore/elevar-entrega` já está na `main`. Crio a branch e rodo os builds de partida em paralelo enquanto leio o código.
`[ferramenta: Bash — Create branch and run baseline backend build]`  `[ferramenta: Bash — Inspect F-14 feature and moderation steps]`  `[ferramenta: Bash — Read Cucumber runner and scenario context]`  `[ferramenta: Bash — Read F-06, F-07, F-01 features and common steps]`

### Claude · 18/11 21:45

Agora `DadosDoCenario` e o código da wishlist e do Currently Playing:
`[ferramenta: Bash — Read scenario data helper and list wishlist/biblioteca files]`  `[ferramenta: Bash — Read wishlist domain and application code]`  `[ferramenta: Bash — Read test session helper, wishlist JPA, Currently Playing code]`

### Claude · 18/11 21:45

O domínio do F-07 já usa `Instant`. Confiro JPA, DTO, tela e a história:
`[ferramenta: Bash — Check F-07 persistence, DTOs, frontend and story]`  `[ferramenta: Bash — Read Postgres adjustments script and story index]`  `[ferramenta: Bash — Read F-07 story text and public controller]`  `[ferramenta: Bash — Find how the frontend handles the substitution modal]`  `[ferramenta: Bash — Inspect frontend structure and package config]`  `[ferramenta: Bash — Look for existing related step definitions]`

### Claude · 18/11 21:46

Lendo o código do Cucumber e da wishlist para escrever os steps da F-06; o build de partida está rodando em segundo plano.
`[ferramenta: Bash — Read catalog step definitions]`  `[ferramenta: Bash — Read the game deactivation use case and repository]`  `[ferramenta: Bash — Find all JPA tables referencing a game]`  `[ferramenta: Bash — Summarize baseline backend test results]`

### Claude · 18/11 21:46

Build de partida verde (234 cenários, 14 pulados por `@pendente`). Confiro a F-14 e o frontend de partida:
`[ferramenta: Bash — Check F-14 header and run baseline frontend tests and build]`  `[ferramenta: Bash — Inspect F-14 feature header bytes]`

### Claude · 18/11 21:46

F-14 já roda (meu grep anterior me confundiu). Partida: backend verde, 14 cenários pulados; frontend com 13 testes verdes e 7 avisos de budget já existentes.

**Fase A1: steps da F-06.**
`[ferramenta: Write — PassosWishlist.java]`

### Claude · 18/11 21:47

Agora os steps da F-07 e o alinhamento da mensagem da RN 2 com o `.feature`:
`[ferramenta: Write — PassosCurrentlyPlaying.java]`  `[ferramenta: Bash — Align F-07 message and remove pending tags]`  `[ferramenta: Bash — Run the Cucumber suite]`  `[ferramenta: Bash — Find the cause of the Cucumber errors]`  `[ferramenta: Bash — Inspect the duplicated profile step]`

### Claude · 18/11 21:48

Reaproveito o step existente da F-08 e confiro o perfil público no "Então":
`[ferramenta: Bash — Remove duplicate step and rerun Cucumber]`  `[ferramenta: Bash — Check Cucumber report counts]`

### Claude · 18/11 21:49

F-06 e F-07 passando (só os 2 da F-01 pulados). Commit:
`[ferramenta: Bash — Commit the F-06/F-07 step definitions]`

### Claude · 18/11 21:49

Apareceu um arquivo novo, `entregaveis/prototipo/figma_publicado.txt`. Vejo o conteúdo:
`[ferramenta: Bash — Read the newly added Figma link file]`

### Claude · 18/11 21:49

O arquivo novo ainda é o link de **edição** do Figma Make (`figma.com/make/...`), não o `*.figma.site` público. Deixo como está e sigo. Agora a **F-01 RN 3**:
`[ferramenta: Bash — Read catalog repository adapter and architecture tests]`  `[ferramenta: Bash — Find exact columns referencing games]`  `[ferramenta: Bash — List game-referencing fields per JPA entity]`  `[ferramenta: Bash — Check favorites and similarity feedback columns]`  `[ferramenta: Bash — Find usages of the deactivate use case]`

### Claude · 18/11 21:50

Implemento a RN 3 com uma porta `VinculosDoJogo` no domínio do catálogo (implementada na infraestrutura) e renomeio o caso de uso para `RemoverJogo`:
`[ferramenta: Bash — Add the links port, adapter and rename the use case]`  `[ferramenta: Bash — Find references to update]`  `[ferramenta: Bash — Update controller and lancamentos steps to the new use case]`

### Claude · 18/11 21:51

Atenção a um conflito: o cenário ativo "Administrador desativa um jogo sem apagar seus dados" remove um jogo **sem vínculos** e espera `INATIVO`, o que contradiz a RN 3. Leio a RN inteira:
`[ferramenta: Bash — Read F-01 RN 3 text and feature history]`  `[ferramenta: Bash — See how existing steps create reviews and lists]`  `[ferramenta: Bash — Check review publishing and list use cases]`  `[ferramenta: Bash — Check review repository and catalog filter]`  `[ferramenta: Bash — Check the Pagina record]`  `[ferramenta: Bash — Update F-01 feature and add RN 3 steps]`  `[ferramenta: Bash — Find the list repository interface name]`

### Claude · 18/11 21:54

Implementando a exclusão definitiva × lógica da F-01 (RN 3) e os steps dela; vou rodar o Cucumber em seguida.
`[ferramenta: Bash — Run Cucumber and ArchUnit after RN 3 changes]`  `[ferramenta: Bash — Read the anonymous repository fake]`  `[ferramenta: Bash — Fix the test fake and rerun]`

### Claude · 18/11 21:55

Zero cenários pulados. Ajusto o tipo no frontend e faço o commit:
`[ferramenta: Bash — Update frontend type and commit RN 3]`

### Claude · 18/11 21:55

**A2: Iterator.** Leio o agregado do fórum para ver como as respostas encadeadas são montadas hoje:
`[ferramenta: Bash — Inspect the forum topic aggregate]`  `[ferramenta: Bash — Check how responses are exposed to the API and UI]`  `[ferramenta: Bash — Find Iterator mentions in CML and docs]`  `[ferramenta: Bash — Read the forum Iterator section of the CML]`

### Claude · 18/11 21:56

Agora escrevo o Iterator no domínio do fórum, com teste unitário:
`[ferramenta: Bash — Read imports and accessors of the forum aggregate]`  `[ferramenta: Bash — Create the reply-tree Iterator in the forum domain]`  `[ferramenta: Bash — Use the Iterator when building the topic API response]`  `[ferramenta: Bash — Read forum test setup and feature mentions]`  `[ferramenta: Bash — Write the Iterator unit test]`

### Claude · 18/11 21:57

Agora um cenário BDD que exercita o percurso pela API do fórum. Vejo os steps existentes da F-13:
`[ferramenta: Bash — Survey F-13 steps and the topic endpoint]`  `[ferramenta: Bash — Read forum step helpers and feature tail]`  `[ferramenta: Bash — Add the threaded replies scenario and steps]`

### Claude · 18/11 21:57

Acrescento a regra do ArchUnit que garante o catálogo upstream de todos os contextos que o referenciam, e rodo tudo:
`[ferramenta: Bash — Add ArchUnit rule and run full backend verify]`

### Claude · 18/11 21:58

Tudo verde: 235 cenários, 0 pulados, ArchUnit com 7 regras. Atualizo o CML (Iterator passa a `[codigo]`) e faço os commits:
`[ferramenta: Bash — Update CML pattern notes and look for a CML validator]`  `[ferramenta: Bash — Look for the Context Mapper VS Code extension]`

### Claude · 18/11 21:58

Há o servidor de linguagem do Context Mapper instalado; valido o CML com um cliente LSP mínimo:
`[ferramenta: Bash — Validate the CML file through the Context Mapper LSP]`

### Claude · 18/11 21:59

Duas mensagens de erro de sintaxe. Comparo com a versão anterior do arquivo para saber se fui eu:
`[ferramenta: Bash — Validate the previous CML version for comparison]`

### Claude · 18/11 21:59

Os 2 erros já existiam antes (vieram da F-14). Corrijo, seguindo como os outros repositórios estão declarados:
`[ferramenta: Bash — See how repositories are declared in the CML]`  `[ferramenta: Bash — Move the moderation repository into its entity and revalidate]`  `[ferramenta: Bash — Read the rest of the moderation context in the CML]`  `[ferramenta: Bash — Fix the log repository declaration and revalidate]`  `[ferramenta: Bash — Fix the warning repository and revalidate]`  `[ferramenta: Bash — Show the remaining CML diagnostics]`

### Claude · 18/11 21:59

CML agora com 0 erros e 0 avisos (só 5 sugestões informativas). Faço os commits da fase A1/A2:
`[ferramenta: Bash — Commit the ArchUnit rule and the Iterator]`

### Claude · 18/11 22:00

**A3: aplicação sem Spring.** Vejo o modelo já migrado e quanto falta por contexto:
`[ferramenta: Bash — Count Spring usage per application package]`  `[ferramenta: Bash — See journal config and which Spring APIs the app layer uses]`

### Claude · 18/11 22:00

Faltam cerca de 75 classes em 20 pacotes. Antes de decidir a abordagem, vejo os casos especiais (eventos, `ObjectProvider`, `Page`, `TransactionTemplate`, `Propagation`):
`[ferramenta: Bash — Locate special Spring usages in the application layer]`  `[ferramenta: Bash — Read the event observers in the application layer]`  `[ferramenta: Bash — Find ObjectProvider, Page and TransactionTemplate usages]`  `[ferramenta: Bash — Read ProcessarLancamentos and the transaction adapter]`  `[ferramenta: Bash — Enumerate annotation variants to migrate]`

### Claude · 18/11 22:01

Crio as anotações e a ligação na infraestrutura:
`[ferramenta: Bash — Add framework-free annotations and their infrastructure binding]`

### Claude · 18/11 22:02

Agora a troca mecânica nos pacotes da aplicação (os casos especiais eu ajusto à mão em seguida):
`[ferramenta: Bash — Mechanically replace Spring annotations in the application layer]`

### Claude · 18/11 22:02

Agora os 8 casos especiais. Primeiro os observadores: os métodos ficam na aplicação e as anotações de evento passam para um adaptador na infraestrutura.
`[ferramenta: Bash — Strip event listener annotations from app observers]`  `[ferramenta: Bash — Create the Spring event listener adapter and read ObjectProvider users]`

### Claude · 18/11 22:02

As fontes que eram opcionais (F-02, F-06, F-11, F-20) já existem. Confiro antes de trocar `ObjectProvider` por injeção direta:
`[ferramenta: Bash — Check that all optional sources have implementations]`  `[ferramenta: Bash — Replace ObjectProvider with direct port injection]`  `[ferramenta: Bash — Move ProcessarLancamentos to the transaction port; check moderation callers]`  `[ferramenta: Bash — Inspect moderation paging usage]`  `[ferramenta: Bash — Move moderation paging to the domain Pagina type]`

### Claude · 18/11 22:03

Nenhum import do Spring sobrou em `aplicacao`. Troco a regra do ArchUnit para valer em `..aplicacao..` inteiro e rodo o `verify`:
`[ferramenta: Bash — Apply the full app-layer rule and run backend verify]`

### Claude · 18/11 22:04

386 testes verdes. Para provar que a ligação das transações funciona de fato (e não só que nada quebrou), acrescento um teste de integração:
`[ferramenta: Bash — Check a MANDATORY method and an existing Spring test setup]`  `[ferramenta: Bash — Add an integration test for the transaction binding]`

### Claude · 18/11 22:05

Passa. Commit da A3:
`[ferramenta: Bash — Commit the application-layer migration]`

### Claude · 18/11 22:05

**A4: endpoints para as telas novas.** Começo pelas estatísticas da F-17:
`[ferramenta: Bash — Read the F-17 story and current statistics API]`  `[ferramenta: Bash — Read statistics query, repository and listing repository]`  `[ferramenta: Bash — Read catalog filter, genre repository and Jogo accessors]`  `[ferramenta: Bash — Read statistics repository adapter]`  `[ferramenta: Bash — Add the community statistics use case and endpoint]`

### Claude · 18/11 22:06

Libero `/api/estatisticas` para visitantes (a ficha do jogo já é pública) e vejo o que existe para a busca global:
`[ferramenta: Bash — Open the new endpoints and check list/user queries]`  `[ferramenta: Bash — Inspect list persistence and moderation visibility API]`  `[ferramenta: Bash — Find the moderation visibility port and list fields]`  `[ferramenta: Bash — Add list title search to the repository]`  `[ferramenta: Bash — Add the global search use case]`  `[ferramenta: Bash — Add the global search controller]`

### Claude · 18/11 22:07

Agora o resumo do menu (`GET /api/perfis/me/resumo`). Vejo o que as conclusões oferecem:
`[ferramenta: Bash — Check conclusion and currently-playing repository queries]`  `[ferramenta: Bash — Confirm repository names and default security rule]`  `[ferramenta: Bash — Add the library summary use case and endpoint]`

### Claude · 18/11 22:07

Testes dos três endpoints. Para as estatísticas, um cenário novo no `f17_estatisticas.feature`; para a busca e o resumo, um teste de integração no estilo do `ModeracaoIntegracaoTest`:
`[ferramenta: Bash — Read integration test style and F-17 step helpers]`  `[ferramenta: Bash — Add the community-table scenario and steps]`  `[ferramenta: Bash — Read the F-17 steps constructor]`  `[ferramenta: Bash — Wire the controller into the F-17 steps]`

### Claude · 18/11 22:08

Agora o teste de integração da busca e do resumo:
`[ferramenta: Bash — Write integration test for search and summary]`  `[ferramenta: Bash — Run full backend verify with the new endpoints]`  `[ferramenta: Bash — Commit the new endpoints]`

### Claude · 18/11 22:09

**A5: documentação.** Leio o README e a `docs/api.md`:
`[ferramenta: Bash — Read README, API doc outline and check PDF tooling]`

### Claude · 18/11 22:09

Os trechos das F-12, F-13 e F-14 no fim do README vão para a `docs/api.md`, que já tem versões antigas das F-12 e F-13. Uso as do README, que são as mais recentes, e acrescento as rotas novas:
`[ferramenta: Bash — Read API doc header and catalog delete row]`  `[ferramenta: Bash — Move endpoint sections to docs/api.md and add new routes]`

### Claude · 18/11 22:10

Agora o README (situação das funcionalidades, arquitetura, padrões e testes):
`[ferramenta: Bash — Update README status, architecture, patterns and tests sections]`  `[ferramenta: Bash — Check CONTRIBUTING for outdated guidance]`  `[ferramenta: Bash — Read the layers table in CONTRIBUTING]`  `[ferramenta: Bash — Update CONTRIBUTING guidance for the new conventions]`

### Claude · 18/11 22:10

Agora as pendências: P3 e P4 resolvidas, propostas de texto para P5 e P7, e as novas que encontrei:
`[ferramenta: Bash — Update pending business-rule questions]`

### Claude · 18/11 22:10

Agora o PDF do domínio. Não há `pandoc`, mas há o `markdown-it` do frontend e o Chrome, que imprime HTML em PDF:
`[ferramenta: Bash — Inspect the domain description files]`  `[ferramenta: Bash — Render the domain markdown to PDF via headless Chrome]`  `[ferramenta: Read — dominio.pdf]`  `[ferramenta: Bash — Screenshot the rendered HTML for a visual check]`  `[ferramenta: Read — preview.png]`

### Claude · 18/11 22:11

O PDF ficou legível (9 páginas). Copio para os entregáveis e atualizo o checklist da Parte A:
`[ferramenta: Bash — Copy the PDF and count scenarios per feature]`  `[ferramenta: Bash — Count executed scenarios per feature from the report]`  `[ferramenta: Bash — Count executed scenarios including outline examples]`

### Claude · 18/11 22:11

257 cenários, todos executados (bate com o relatório). Reescrevo o checklist com o estado da Parte A:
`[ferramenta: Bash — Update the delivery checklist for Part A]`  `[ferramenta: Bash — Inspect the presentation-layer row bytes]`  `[ferramenta: Bash — Print exact text of the presentation row]`  `[ferramenta: Bash — Print current matrix and todo lines exactly]`

### Claude · 18/11 22:12

O checklist mudou no disco desde a minha leitura (linhas da F-14 e da apresentação diferentes). Confiro se é alteração não commitada de outra pessoa:
`[ferramenta: Bash — Check whether the checklist has outside changes]`

### Claude · 18/11 22:12

Não há alteração externa; a versão commitada só difere da que eu tinha anotado. Ajusto as substituições ao texto real:
`[ferramenta: Bash — Apply checklist updates against the real text]`  `[ferramenta: Bash — Finish checklist rows and commit Part A docs]`

### Claude · 18/11 22:13

**Parte A concluída.** Começo a **Parte B** pelo shell. Leio o layout atual, as rotas e os tokens:
`[ferramenta: Bash — Read the app shell, routes and component]`  `[ferramenta: Bash — Read global styles and shell styles]`

### Claude · 18/11 22:13

O shell e o volume das telas determinam o plano da Parte B. Vejo o tamanho de cada tela e os serviços de API do frontend:
`[ferramenta: Bash — Gauge frontend page sizes and shared folder notes]`  `[ferramenta: Bash — Read catalog, wishlist, statistics and unread services]`  `[ferramenta: Bash — Check wishlist response shape and frontend usages]`  `[ferramenta: Bash — Find where wishlist and related services are used]`

### Claude · 18/11 22:13

Antes de escrever os componentes, vejo de onde virão "plataforma" e "ano" no card de pôster (metadados do jogo):
`[ferramenta: Bash — Find how platforms are stored in game metadata]`  `[ferramenta: Bash — Find metadata parsing in the frontend and backend]`  `[ferramenta: Bash — Inspect seeded catalog metadata]`  `[ferramenta: Bash — Check platform metadata in forms and Steam import]`

### Claude · 18/11 22:14

Os jogos guardam `plataformas` no `metadadosJson`. Vejo o gradiente de capa da Início, que será o padrão para jogo sem capa:
`[ferramenta: Bash — Look at the home page gradient fallback and layout]`

### Claude · 18/11 22:14

Começo pela base compartilhada: serviços de API novos e utilitários de apresentação do jogo.
`[ferramenta: Bash — Add frontend API services for the new endpoints]`

### Claude · 18/11 22:14

Agora os utilitários do jogo e o serviço da vitrine (catálogo + notas da F-17 + wishlist numa só carga):
`[ferramenta: Bash — Add game presentation helpers and the showcase service]`  `[ferramenta: Bash — Read the current catalog page]`

### Claude · 18/11 22:15

Agora os componentes compartilhados. Primeiro o cabeçalho de página, chips, abas e badge:
`[ferramenta: Bash — Let the catalog service send F-01 filters]`  `[ferramenta: Bash — Read the origin and status enums]`

### Claude · 18/11 22:15

Enums batem. Escrevo os componentes de UI compartilhados:
`[ferramenta: Bash — Create page header, chips, tabs and badge components]`

### Claude · 18/11 22:15

Agora o card de pôster, a linha de biblioteca, os estados e o modal:
`[ferramenta: Bash — Create icons, icon component and poster card]`  `[ferramenta: Bash — Create library row, state and modal components]`

### Claude · 18/11 22:16

Toasts e confirmação de ações destrutivas, como serviços com um componente hospedeiro no shell:
`[ferramenta: Bash — Create toast and confirmation service and host component]`

### Claude · 18/11 22:17

Antes do shell, vejo o editor do journal (para o modal "+ Registrar") e o serviço de notificações (para o ponto do sino):
`[ferramenta: Bash — Read the journal editor and notifications service]`

### Claude · 18/11 22:17

O editor já é um `<dialog>` reaproveitável (`abrir()`). O protótipo diz "0 de 5 tags" e o editor diz 6. Confiro a RN:
`[ferramenta: Bash — Check the journal tag limit business rule]`  `[ferramenta: Bash — Check the tag limit in the story and glossary]`  `[ferramenta: Write — app.ts]`  `[ferramenta: Write — app.html]`  `[ferramenta: Write — app.scss]`  `[ferramenta: Bash — Check the shell spec and compile the app]`

### Claude · 18/11 22:18

Compila. Agora as classes globais de página (larga e estreita), a linha de filtros inline, chips cinza e a grade de pôsteres em `styles.scss`:
`[ferramenta: Bash — Add global page width, filter row and button classes]`

### Claude · 18/11 22:18

Agora as telas. Começo pela **Descobrir** e pela **Jogos** (`/catalogo`), que compartilham a vitrine. Acrescento a alternância da wishlist ao serviço:
`[ferramenta: Bash — Create the Discover page and sort helper]`

### Claude · 18/11 22:19

Agora a **Jogos** (`/catalogo`), com os filtros da F-01 virando chips e selects inline e as ações de gestão preservadas:
`[ferramenta: Bash — Rewrite the catalog page as a poster grid with F-01 filters]`

### Claude · 18/11 22:19

Agora a **Wishlist** (nova), com o seletor de prioridade da F-06:
`[ferramenta: Bash — Create the Wishlist page with priority selector]`

### Claude · 18/11 22:20

Agora **Estatísticas** e **Busca** (novas):
`[ferramenta: Bash — Create the community statistics and search pages]`

### Claude · 18/11 22:21

Confiro se o locale `pt-BR` está registrado (o `number` pipe da tabela usa) e adiciono as rotas novas:
`[ferramenta: Bash — Check locale registration]`  `[ferramenta: Bash — Inventory pipe usages to assess a global locale change]`

### Claude · 18/11 22:21

Registro o `pt-BR` como locale da aplicação (moeda e datas passam a sair no formato brasileiro, como no protótipo) e incluo as rotas:
`[ferramenta: Bash — Register pt-BR locale, add routes and build]`

### Claude · 18/11 22:21

Compila sem erros. Para comparar visualmente, subo o backend (H2) e o frontend em segundo plano e vejo se há Playwright disponível:
`[ferramenta: Bash — Check Playwright availability and free ports]`

### Claude · 18/11 22:21

Sem Playwright instalado. Instalo só o `playwright-core` no scratchpad (usa o Chrome já instalado, sem baixar navegador) e subo os servidores:
`[ferramenta: Bash — Install playwright-core in the scratchpad]`  `[ferramenta: Bash — Run the backend with the H2 profile]`  `[ferramenta: Bash — Run the Angular dev server]`

### Claude · 18/11 22:21

Enquanto sobem, escrevo o script de captura. Vejo como a sessão é guardada no navegador:
`[ferramenta: Bash — Find how the session is stored and the login endpoint]`  `[ferramenta: Bash — Write the screenshot script and check server status]`  `[ferramenta: Bash — Wait for the API and capture the new screens]`  `[ferramenta: Read — descobrir.png]`  `[ferramenta: Read — catalogo.png]`

### Claude · 18/11 22:22

A estrutura está como o protótipo descreve. Um defeito: o "Remover" herdou um estilo global `button.remover` (fundo vermelho). Corrijo e vejo as outras telas:
`[ferramenta: Bash — Rename the remove button class to avoid the global style]`  `[ferramenta: Read — estatisticas.png]`  `[ferramenta: Read — busca.png]`

### Claude · 18/11 22:22

As telas novas ficaram coerentes. Rodo os testes e faço o commit desta etapa (shell, componentes compartilhados e as quatro telas novas):
`[ferramenta: Bash — Run frontend unit tests]`  `[ferramenta: Bash — Commit the shell, shared UI and new screens]`

### Claude · 18/11 22:22

Agora as telas existentes. Começo pela **Início** (tirar a barra superior própria, que agora é do shell) e vejo o resto do template:
`[ferramenta: Bash — Read the rest of the home template]`

### Claude · 18/11 22:23

A seção "Da sua comunidade" usa dados fixos (Rafa Nunes, ♡ 128, "Desafio do mês" 67%), o que contraria a regra de não inventar dados. Vejo quais fontes reais de atividade existem:
`[ferramenta: Bash — List journal and forum API calls and home page data loading]`  `[ferramenta: Bash — Read the home page component logic]`  `[ferramenta: Bash — Read forum topic summary and release types]`

### Claude · 18/11 22:23

Edito a Início: tiro a barra própria, troco os dados fixos por dados reais (tópicos recentes da comunidade, nota da F-17, wishlist de verdade) e tiro o "Desafio do mês":
`[ferramenta: Bash — Replace fake home data with real sources in the template]`  `[ferramenta: Bash — Wire real data into the home page component]`

### Claude · 18/11 22:23

Removo do SCSS da Início os estilos das partes que saíram (isso também ajuda no aviso de budget):
`[ferramenta: Bash — Drop dead home styles and rebuild]`  `[ferramenta: Bash — Capture the home page]`  `[ferramenta: Bash — Check dev server and retry the capture]`  `[ferramenta: Read — inicio.png]`

### Claude · 18/11 22:24

A Início funciona com dados reais e sem a barra duplicada. Commit e sigo para as telas da biblioteca:
`[ferramenta: Bash — Commit home changes and read the currently-playing page]`  `[ferramenta: Bash — Read the currently-playing service types]`

### Claude · 18/11 22:25

Reescrevo a **Em andamento** com a linha de biblioteca, data **e hora** de início (RN 3) e as mesmas chamadas de API:
`[ferramenta: Bash — Rewrite the in-progress page and read the completions page]`

### Claude · 18/11 22:25

A **Zerados** já tem a estrutura pedida; aplico só largura estreita, cabeçalho padrão e os botões da biblioteca ("Editar" em texto, "Excluir" vermelho translúcido):
`[ferramenta: Bash — Inspect the rest of the completions page]`  `[ferramenta: Bash — Apply the shared header and buttons to the completions page]`  `[ferramenta: Bash — Read the per-game grouping in the completions page]`  `[ferramenta: Bash — Finish completions page and read the journal page]`

### Claude · 18/11 22:25

Para o **Journal**: filtros aplicados na hora, linha do tempo vertical agrupada por data e cards com imagem à esquerda. Vejo a lógica do componente:
`[ferramenta: Bash — Read the journal entries component logic]`  `[ferramenta: Bash — Check journal template tail, imports and entry type]`  `[ferramenta: Bash — Rewrite the journal entries as a vertical timeline]`

### Claude · 18/11 22:26

A **Timeline** já é vertical; tiro o "← Game Tracker", aplico a largura estreita e o cabeçalho padrão:
`[ferramenta: Bash — Apply narrow width and shared header to the timeline]`  `[ferramenta: Bash — Build and capture the library and journal screens]`

### Claude · 18/11 22:27

O login esgotou o tempo enquanto o servidor de desenvolvimento recompilava. Aumento o prazo do script e repito:
`[ferramenta: Bash — Retry the captures with a longer login timeout]`

### Claude · 18/11 22:27

As telas estão vazias para o admin. Para avaliar as linhas, crio dados de teste pela própria API (wishlist, jogo em andamento, zerado, entrada de journal, tópico e lista):
`[ferramenta: Bash — Find write endpoints for seeding test data]`  `[ferramenta: Bash — Seed local test data through the API]`  `[ferramenta: Bash — Recapture library screens with data]`  `[ferramenta: Read — journal.png]`  `[ferramenta: Read — emandamento.png]`  `[ferramenta: Read — zerados.png]`

### Claude · 18/11 22:28

Duas correções: a data saiu "nov.." (o `MMM` em pt-BR já traz o ponto) e ajusto o padrão nas duas telas:
`[ferramenta: Bash — Fix date patterns, test and commit library and journal]`

### Claude · 18/11 22:28

Agora **Listas** (formulário inline vira modal; cards em 2 colunas com o leque de capas):
`[ferramenta: Bash — Read the lists page and list types]`  `[ferramenta: Bash — Rewrite the lists page with modal and fanned covers]`

### Claude · 18/11 22:29

Agora **Notificações**:
`[ferramenta: Bash — Read the notifications page]`  `[ferramenta: Write — notificacoes.page.ts]`  `[ferramenta: Bash — Find back links and the pagination text bug]`  `[ferramenta: Bash — Inspect the forum pagination text bug]`  `[ferramenta: Bash — Inspect the forum pagination response]`

### Claude · 18/11 22:29

A API do fórum está correta hoje, mas o texto "Mostrando…" não existe no protótipo e já apareceu com números negativos. Removo o texto e os helpers que só ele usava:
`[ferramenta: Bash — Remove the forum pagination summary text]`

### Claude · 18/11 22:29

O tópico já tem o "← Voltar à comunidade" e a estrutura pedida. Agora o **Marketplace**:
`[ferramenta: Bash — Read the marketplace page and routes]`  `[ferramenta: Bash — See how buying and chatting start from an ad]`  `[ferramenta: Bash — Read the conversation start logic of the ad page]`  `[ferramenta: Bash — Check the public profile service]`

### Claude · 18/11 22:30

Reescrevo o **Marketplace**: hero, filtros inline aplicados na hora, cards em 4 colunas com "Conversar" e "Comprar" (oculto em anúncio só de troca ou do próprio usuário):
`[ferramenta: Bash — Rewrite the marketplace listing page]`

### Claude · 18/11 22:31

You've hit your 5-hour limit · resets 2am (America/Recife)

### Marina · 19/11 08:26

pode continusr

### Claude · 19/11 08:26

Continuando. Capturo as telas recém-alteradas antes do commit:
`[ferramenta: Bash — Capture lists, marketplace and notifications]`  `[ferramenta: Read — marketplace.png]`  `[ferramenta: Read — listas.png]`

### Claude · 19/11 08:26

Ambas corretas. Commit e sigo para anúncio, mensagens e pedidos:
`[ferramenta: Bash — Commit and read ad and messages pages]`

### Claude · 19/11 08:26

Ajusto o **anúncio** (volta "← Voltar ao marketplace", eyebrow, reputação do vendedor, box de proteção e botões de largura total). Vejo o serviço de reputação:
`[ferramenta: Bash — Read reputation service and marketplace routes]`  `[ferramenta: Bash — Read reputation method name and route header]`

### Claude · 19/11 08:26

Edito o anúncio:
`[ferramenta: Bash — Restyle the ad detail page]`

### Claude · 19/11 08:27

Agora **Mensagens em duas colunas**: a lista fica à esquerda e a conversa entra como rota filha `:id` à direita. Vejo o topo da conversa:
`[ferramenta: Bash — Read conversation page header and styles]`  `[ferramenta: Bash — See where the conversation id is used]`  `[ferramenta: Bash — Read conversation constructor and loader]`  `[ferramenta: Bash — Make the conversation react to route changes and nest it]`

### Claude · 19/11 08:27

Agora a lista em duas colunas:
`[ferramenta: Bash — Turn the messages page into two columns and build]`

### Claude · 19/11 08:28

Para testar mensagens e pedidos preciso de um anúncio e de uma conversa. Vejo como o anúncio recebe fotos:
`[ferramenta: Bash — Find ad creation and photo upload endpoints]`  `[ferramenta: Bash — Read the photo upload call and enum values]`  `[ferramenta: Bash — Seed a second user, an ad and a conversation]`  `[ferramenta: Bash — Capture marketplace, ad and messages]`  `[ferramenta: Read — anuncio.png]`  `[ferramenta: Read — mensagens.png]`

### Claude · 19/11 08:28

Duas colunas funcionando. O card da lista está sendo cortado à direita; ajusto:
`[ferramenta: Bash — Inspect the conversation card styles]`  `[ferramenta: Bash — Fix card overflow and read the orders page]`  `[ferramenta: Bash — Read the rest of the orders page and status types]`

### Claude · 19/11 08:28

A **Meus pedidos** é a F-20 (sua). Mantenho todos os fluxos e mudo a apresentação: largura estreita, saldo no subtítulo, abas sublinhadas com "Reputação" e o stepper horizontal:
`[ferramenta: Bash — Read the orders page component state]`  `[ferramenta: Bash — Add tabs, reputation tab and stepper to orders]`  `[ferramenta: Bash — Style orders page and build]`

### Claude · 19/11 08:29

Crio um pedido de teste (compra direta do admin, com PIX) para ver o stepper:
`[ferramenta: Bash — Find the order creation payload]`  `[ferramenta: Bash — Create a test order and capture the orders page]`  `[ferramenta: Read — pedidos.png]`

### Claude · 19/11 08:29

Stepper e abas ficaram como descrito. Commit:
`[ferramenta: Bash — Commit and read the game detail page]`  `[ferramenta: Bash — Read the rest of the detail template]`

### Claude · 19/11 08:30

Reestruturo o topo do **detalhe do jogo**. Antes, confiro se o fórum aceita filtro por jogo na URL (para a aba "Fórum"):
`[ferramenta: Bash — Check forum query params and detail page state]`  `[ferramenta: Bash — Find the forum page game filter]`

### Claude · 19/11 08:30

Agora edito o detalhe do jogo e deixo o fórum aceitar `?jogo=` na URL:
`[ferramenta: Bash — Restructure the game detail hero, actions and tabs]`  `[ferramenta: Bash — Inspect tabs and sheet styles to adjust]`  `[ferramenta: Bash — Update detail page styles and build]`  `[ferramenta: Bash — Locate the broken chips rule]`  `[ferramenta: Bash — Fix the stylesheet, rebuild and capture the detail page]`  `[ferramenta: Bash — Retry detail capture after dev server rebuild]`

### Claude · 19/11 08:32

Verificando a captura do detalhe do jogo reestruturado.
`[ferramenta: Read — detalhe.png]`

### Claude · 19/11 08:32

Ajuste: o select de progresso ocupa a linha inteira; ele deve ficar ao lado do "✓ Em andamento":
`[ferramenta: Bash — Place the progress select next to the primary button]`  `[ferramenta: Bash — Read the profile page top bar]`

### Claude · 19/11 08:32

Removo a barra duplicada do Perfil (e os estilos dela), que agora vem do shell:
`[ferramenta: Bash — Remove the profile's own top bar and run a production build]`

### Claude · 19/11 08:32

Os avisos de budget caíram de 7 para 6, e nenhum arquivo novo entrou na lista. O `app.scss` já estava acima do limite antes e cresceu com o shell; registro isso. Commit:
`[ferramenta: Bash — Commit game detail and profile changes]`

### Claude · 19/11 08:32

**B4: testes do frontend.** Vejo o estilo dos specs existentes:
`[ferramenta: Bash — Read an existing component spec]`  `[ferramenta: Bash — Add specs for shared components and helpers]`

### Claude · 19/11 08:33

Agora os specs das quatro telas novas, com as respostas da API simuladas:
`[ferramenta: Bash — Add page specs and run the frontend tests]`

### Claude · 19/11 08:33

A Wishlist busca a lista duas vezes (a própria e a da vitrine). Ajusto o teste para responder às duas:
`[ferramenta: Bash — Fix the wishlist spec and rerun tests]`

### Claude · 19/11 08:33

26 testes verdes. Commit e gero as capturas finais em `docs/front-paridade/`:
`[ferramenta: Bash — Commit tests and capture all screens into docs]`

### Claude · 19/11 08:34

Um 422 é esperado (o checkout de um anúncio que já virou pedido). Confiro as capturas responsivas e as telas que ainda não tinha visto:
`[ferramenta: Read — celular-inicio.png]`  `[ferramenta: Read — tablet-descobrir.png]`  `[ferramenta: Read — 17-topico.png]`  `[ferramenta: Read — 18-lancamentos.png]`

### Claude · 19/11 08:34

Responsivo (trilho de ícones e barra inferior), tópico e lançamentos estão coerentes. Escrevo o `docs/front-paridade.md`:
`[ferramenta: Write — front-paridade.md]`

### Claude · 19/11 08:35

Atualizo o checklist e o README com a Parte B e rodo a verificação final completa:
`[ferramenta: Bash — Update checklist and README, check Docker]`

### Claude · 19/11 08:35

Paro os servidores de desenvolvimento (as portas 8080 e 4200 são as do Docker) e rodo os três builds:
`[ferramenta: Bash — Stop dev servers and run final backend and frontend builds]`  `[ferramenta: Bash — Check compose variables and running projects]`  `[ferramenta: Bash — List running containers and their ports]`

### Claude · 19/11 08:37

Sem conflito de portas (o outro projeto usa a 8081). Subo a stack com credenciais temporárias, testo e derrubo em seguida:
`[ferramenta: Bash — Bring up the full Docker stack and smoke-test it]`

### Claude · 19/11 08:39

A stack sobe e o proxy do Nginx responde. Confiro o log do backend no Postgres:
`[ferramenta: Bash — Check the backend container logs for errors]`

### Claude · 19/11 08:39

Sem erros. Derrubo a stack de verificação (só os volumes criados por ela) e faço o commit final da documentação:
`[ferramenta: Bash — Tear down the stack and commit the parity docs]`

### Claude · 19/11 08:39

Concluí as duas partes na branch `chore/entrega-final`, em 15 commits locais. Não fiz push nem abri PR.

**Antes de tudo:** as capturas do protótipo (`prototipo-telas.zip`) não estavam no repositório nem na máquina, e o link do Figma Make pede login. Por isso a Parte B foi feita pela descrição tela a tela do seu roteiro, sem comparar lado a lado com as imagens.

**Verificação final:**
- `./mvnw verify` passou: 393 testes, 236 testes do Cucumber, nenhum pulado e nenhum `@pendente`.
- `npm test` passou com 26 testes, e `npm run build` também.
- `docker compose up --build` subiu banco, API e frontend sem erros no log do Postgres. Usei credenciais temporárias e derrubei tudo depois.

## Resumo por fase

- **A1, BDD:**
  - Criei os steps da wishlist (F-06) e do Currently Playing (F-07).
  - O início da jogatina já guardava data e hora no backend, então a P3 só faltava na tela.
  - A mensagem da RN 2 da F-07 passou a ser a do cenário.
  - **F-01 RN 3:** jogo sem vínculos é excluído de vez; com vínculos, fica inativo. O catálogo consulta os vínculos por uma porta, sem depender dos outros contextos, e há uma regra nova no ArchUnit garantindo isso.
  - **Atenção:** o cenário "desativa um jogo sem apagar seus dados" removia um jogo sem vínculos, o que contradiz a RN. Dei a ele um vínculo (uma lista) e registrei na P4.
- **A2, Iterator:** percorre as respostas encadeadas do fórum em profundidade. A API do tópico usa esse percurso, com teste unitário e um cenário novo. No CML, corrigi também 2 erros de sintaxe que vieram da F-14; agora são 0 erros.
- **A3, aplicação sem Spring:** a regra do ArchUnit vale para a aplicação inteira.
  - **Desviei do modelo pedido:** em vez de reescrever cerca de 58 métodos de cinco integrantes com `ExecutorDeTransacao`, criei duas anotações Java puras (`@CasoDeUso`, `@Transacional`).
  - A infraestrutura aplica essas anotações com o mesmo mecanismo de transação do Spring, então propagação e rollback não mudam. Um teste de integração confere isso.
- **A4, endpoints novos:** `/api/estatisticas`, `/api/busca` e `/api/perfis/me/resumo`, cada um com teste.
- **A5, documentação:**
  - Os endpoints das F-12, F-13 e F-14 saíram do README para a `docs/api.md`.
  - O PDF do domínio foi regerado a partir do `.md`.
  - Deixei propostas de texto para P5 e P7 em `pendencias.md`.
- **Parte B:**
  - Shell novo: menu com contadores reais, barra superior em todas as telas e layout responsivo.
  - Componentes compartilhados em `shared/ui`.
  - Quatro telas novas: Descobrir, Wishlist, Estatísticas e Busca. As demais foram reestilizadas.
  - O status de cada tela está em `docs/front-paridade.md`, e as capturas em `docs/front-paridade/`.

## O que ficou como `TODO(grupo)`

- Acesso do @profsauloaraujo ao repositório.
- Publicar o Figma Make: o `figma_publicado.txt` que apareceu na pasta ainda é o link de edição, não o `*.figma.site`. Não mexi nele.
- Trocar os segredos.
- Interações de IA de cada integrante.
- Slides.
- Responsável pelo Iterator.
- Decidir P5, P7, P9 e P10.
- Exportar as telas do protótipo para comparar.

## Diferenças de protótipo que ficaram

- **Início:** "Desafio do mês" e as atividades fictícias saíram. "Da sua comunidade" mostra os tópicos recentes do fórum, porque não existe uma timeline pública entre usuários.
- **Estatísticas:** sem "%" e sem "R$". A RN não define a base do percentual e a ficha só guarda a quantidade de negociações (P9).
- **Detalhe do jogo:** sem as barras de distribuição de notas, que a API não fornece.
- **Busca:** sem busca de pessoas e de reviews, por falta de consulta pública para isso.
- **Nova entrada no Journal:** o contador diz "de 6 tags", que é a regra no código, e não 5 como no protótipo.
- **Checkout:** continua como página, não como modal sobre o anúncio.
- **Comunidade:** sem o badge de novidades, que não tem dado real.

## Riscos

- Medidas finas podem divergir do protótipo, já que não houve comparação com as capturas.
- O `app.scss` continua acima do limite de tamanho, como já estava antes, e cresceu com o shell.
- Novas pendências registradas: P9 (percentuais da F-17) e P10 (exclusão de desenvolvedora).

### Marina · 19/11 08:42

faca o commit do figma publicado que eu coloquei
`[ferramenta: Bash — Commit the Figma link file]`

### Claude · 19/11 08:42

Fiz o commit do `entregaveis/prototipo/figma_publicado.txt` na branch `chore/entrega-final` (`a304bc7`), sem push.

O link no arquivo ainda é o de **edição** do Figma Make (`figma.com/make/...`), que pede login. O professor só consegue abrir sem conta o link público `*.figma.site`, que sai do botão **Publish** do Figma Make. Quando tiver esse link, me mande que eu atualizo o `figma_publicado.txt` e o `prototipo.md`.

### Marina · 19/11 08:43

antes de subir, eu quero rodar o projeto pra testar

### Claude · 19/11 08:43

Subo o backend no perfil H2 e o frontend em segundo plano:
`[ferramenta: Bash — Run the backend with the H2 profile]`  `[ferramenta: Bash — Run the Angular dev server]`  `[ferramenta: Bash — Wait for both servers to be ready]`

### Claude · 19/11 08:44

O projeto está rodando. Abra **http://localhost:4200**. A API está em http://localhost:8080.

| Conta | E-mail | Senha | Papel |
|---|---|---|---|
| Administrador | `admin@gametracker.local` | `admin12345` | ADMINISTRADOR (vê "Gerenciar catálogo" e "Moderação") |
| Desenvolvedor | `dev@gametracker.local` | `dev12345` | DESENVOLVEDOR |
| Jogador comum | crie em `/cadastro` | | COMUM |

O banco H2 fica na memória: ele sobe só com o catálogo de exemplo (3 jogos) e perde tudo quando o servidor para. Os dados de teste que eu tinha criado antes não existem mais. Se quiser telas já preenchidas (wishlist, jogo em andamento, zerado, journal, tópico, lista, anúncio, conversa e pedido), posso recriá-los pela API.

Para testar o que mudou:
- **Menu e barra superior:** `Ctrl/⌘+K` na busca, o sino e "+ Registrar", que abre o editor do Journal.
- **Telas novas:** Descobrir, Wishlist (coração nos pôsteres, prioridade), Estatísticas e Busca.
- **F-01 RN 3:** remova um jogo sem vínculos (exclusão definitiva) e outro com review ou lista (fica inativo).
- **F-07:** "Jogar agora" no detalhe do jogo; a tela Em andamento mostra a data e a hora de início.
- **Mensagens:** lista e conversa lado a lado.
- **Responsivo:** estreite a janela para menos de 1000 px (menu só com ícones) e de 700 px (barra inferior).

Os dois servidores ficam ligados até você pedir para eu parar.

### Marina · 19/11 08:47

ok, pode fazer o push e abrir o mr
`[ferramenta: Bash — Check working tree, upstream changes and gh auth]`

### Claude · 19/11 08:47

Árvore limpa e a `main` não andou. Faço o push e abro o PR:
`[ferramenta: Bash — Push the branch and open the pull request]`

### Claude · 19/11 08:47

O descritivo do PR foi escrito para os outros integrantes revisarem.

Fiz o push da `chore/entrega-final` e abri o PR contra a `main`: **https://github.com/marinaghoffmann/ProjetoRequisitos/pull/34**

A descrição resume as duas partes e inclui uma tabela dizendo o que cada integrante deve conferir na sua parte. Também traz os comandos de teste e a lista do que ainda depende do grupo. Seguindo a sua preferência, não coloquei atribuição ao Claude.

O PR mexe em código de todos. Os pontos que mais pedem revisão são:
- o cenário da F-01 que eu ajustei (Caio);
- a moderação, que agora devolve `Pagina` em vez de `Page` (Henrique);
- os observadores das F-16 e F-17 (Davi).

Os servidores locais continuam rodando, caso queira seguir testando.

### Marina · 19/11 09:01

# Prompt: ajustes finais (pendências, responsáveis pelos padrões e padrão do Caio)

> Cole no Claude Code, na raiz do repositório, na branch `chore/entrega-final`.

---

Você vai fazer três ajustes finais no Game Tracker. Antes de começar, leia:
- `README.md`
- `docs/checklist-entrega.md`
- `docs/pendencias.md`
- `entregaveis/ia/declaracao_uso_ia.md`

Regras de trabalho:
- Faça um commit por tarefa, no padrão `tipo(escopo): descrição` do `CONTRIBUTING.md`.
- Rode `./mvnw verify` (em `backend/`) antes de começar e ao final. Termine com o build verde.

## Divisão oficial do grupo (fonte da verdade)

O grupo usa uma numeração interna; os artefatos usam a oficial. Vale esta divisão:

| Integrante | Funcionalidades (oficial) | Numeração interna |
|---|---|---|
| Caio | F-01 Catálogo, F-06 Wishlist, F-07 Currently Playing, F-18 Anúncios | 1, 4, 5, 15 |
| Lavínia | F-02 Reviews, F-04 Listas, F-10 Similaridade | 2, 3, 7 |
| Bruno | F-08 Favoritos/perfil, F-11 Zerados, F-15 Journal | 6, 8, 12 |
| Henrique | F-12 Lançamentos, F-13 Fórum, F-14 Moderação | 9, 10, 11 |
| Davi | F-16 Timeline, F-17 Estatísticas, F-21 Reputação | 13, 14, 18 |
| Marina | F-19 Chat e propostas, F-20 Pedido e checkout | 16, 17 |

Regra do professor: **cada integrante usa pelo menos um padrão** (Iterator, Decorator, Observer, Proxy, Strategy, Template Method), e **todos os seis aparecem no projeto**.

## 1. Fechar as pendências de regra e tirá-las do repositório

Não há mais nada a decidir: em todas as pendências vale **o comportamento que o código já tem**. Alinhe os textos ao código, **sem mudar código de produção**:

- **P5 (F-01, base externa):** aplique a "Opção A" que já está em `pendencias.md`.
  - Na história da F-01 em `entregaveis/historias/historias_game_tracker.txt`, troque "ex: IGDB ou RAWG" pela loja **Steam**.
  - Crie o termo "Base externa de jogos" no glossário de `entregaveis/dominio/descricao_do_dominio.md`.
  - No `entregaveis/cml/game_tracker.cml`, troque `IgdbGateway` por `SteamGateway`.
  - Procure "IGDB" e "RAWG" em todo o repositório e alinhe o que sobrar.
- **P7 (F-13, imagens no fórum):** acrescente ao glossário o termo "Imagem do fórum", com o texto proposto. Na história da F-13, acrescente as imagens à **descrição** (PNG, JPG ou WEBP de até 5 MB), sem criar uma RN nova.
- **P9 (F-17, percentuais):** a ficha guarda contagens e médias. Ajuste o texto da RN 2 da F-17 nas histórias e no glossário para "médias com duas casas decimais", tirando a menção a percentuais. Na linha 25 do `docs/front-paridade.md`, troque a justificativa "pendência P9" por "a ficha registra totais e médias (F-17 RN 2)".
- **P10 (F-01 RN 3, desenvolvedora):** registre na história da F-01 que a remoção de um perfil de desenvolvedora é **sempre lógica**, como o código faz. Acrescente um cenário em `f01_catalogo_jogos.feature`: "Administrador desativa uma desenvolvedora" (a desenvolvedora sai das consultas e os jogos continuam), com o step correspondente.
- Regere `entregaveis/dominio/descricao_do_dominio.pdf` a partir do `.md`, como foi feito em 18/11.
- Confira no Context Mapper que o CML continua sem erros.

Depois de alinhar tudo, **apague o `docs/pendencias.md`** e remova as referências a ele e às pendências:
- `docs/checklist-entrega.md`: item 3a, a frase "Dúvidas de regra em…" e o item "Decidir as pendências" da seção 5;
- `docs/front-paridade.md`;
- a frase em `entregaveis/ia/declaracao_uso_ia.md`: troque por "quando houve dúvida, o grupo decidiu e o texto foi alinhado ao código".

**Não altere** o registro histórico `entregaveis/ia/interacoes/marina-claude-code-2026-11-17.md`.

## 2. Padrão de projeto do Caio: Proxy de cache nas capturas da Steam (F-01)

**Problema real:** a cada abertura da página de um jogo, o `ConsultarCapturasJogo` chama a Steam pelo `SteamCapturas`, repetindo requisições externas para os mesmos dados. Isso deixa a página lenta e arrisca o limite de requisições da Steam.

Implemente um **Proxy de cache**:
- **Classe:** `CapturasEmCache implements BuscadorDeCapturas`, no pacote `aplicacao/catalogo`, em Java puro. A regra do ArchUnit "aplicação sem Spring" continua valendo.
- **Funcionamento:**
  - Ela tem a mesma interface do objeto real e o envolve.
  - Guarda o resultado por `appId` durante um tempo de validade configurável (padrão: 24 h), usando um `Clock` injetado para poder ser testado.
  - Só chama o `SteamCapturas` quando não há entrada ou a entrada venceu.
  - Se a Steam falhar e houver uma entrada vencida, devolve a entrada vencida em vez de quebrar a página. Sem entrada nenhuma, propaga o comportamento atual.
  - O cache é limitado (por exemplo, 500 jogos, descartando o mais antigo), para não crescer sem fim.
- **Ligação:** na configuração da infraestrutura do catálogo, o `ConsultarCapturasJogo` recebe o `CapturasEmCache(new SteamCapturas(...), clock, validade)`. O caso de uso não muda. A validade fica em `app.catalogo.capturas-cache-validade` (padrão `PT24H`).
- **Comentário curto** na classe: "Padrão **Proxy** (de cache), F-01".
- **Teste unitário** `CapturasEmCacheTest`, com um `BuscadorDeCapturas` falso que conta as chamadas. Ele deve cobrir:
  1. a segunda consulta do mesmo `appId` não chama o real;
  2. depois da validade, chama de novo;
  3. falha do real com entrada vencida devolve a entrada vencida;
  4. o limite de tamanho descarta a mais antiga.

## 3. Responsáveis pelos padrões no README e no checklist

Atualize a tabela "Padrões de projeto" do `README.md` e a seção 3 do `docs/checklist-entrega.md`:
- **Iterator** (`IteradorDeRespostas`, F-13): responsável **Henrique**, porque o fórum é dele. Tire o `TODO(grupo)`.
- Nova linha **Proxy (de cache)**: `CapturasEmCache` (F-01), responsável **Caio**, com teste `CapturasEmCacheTest`.
- Mantenha as outras linhas como estão:
  - Lavínia: Strategy (F-10);
  - Marina: Strategy (F-20), Proxy (F-19) e Template Method (F-19/F-20);
  - Davi: Observer (F-16/F-17);
  - Henrique: Template Method (F-14);
  - Bruno e Henrique: Decorator (F-15/F-14).
- Logo abaixo da tabela do README, acrescente um resumo por integrante, conferindo que **todos os seis têm pelo menos um padrão** e que **os seis padrões aparecem**:

  | Integrante | Padrões |
  |---|---|
  | Caio | Proxy |
  | Lavínia | Strategy |
  | Bruno | Decorator |
  | Henrique | Template Method, Decorator, Iterator |
  | Davi | Observer |
  | Marina | Strategy, Proxy, Template Method |

- Atualize a lista "Testes dos padrões", acrescentando o `CapturasEmCacheTest`.
- Confira se a tabela de integrantes do README e a coluna "Resp." da matriz do checklist batem com a divisão oficial acima. Se algo divergir, corrija.
- **Não altere** as autorias descritas na declaração de IA.

## Critério de pronto

- `./mvnw verify` verde. Inclui o `CapturasEmCacheTest`, o cenário novo da F-01 e o ArchUnit.
- `docs/pendencias.md` não existe mais e nenhum arquivo aponta para ele.
- Não sobra "IGDB" nem "RAWG" nos entregáveis.
- README e checklist mostram os seis integrantes com pelo menos um padrão cada, e os seis padrões presentes.
- Sem nenhum `TODO(grupo)` sobre padrões.

Ao terminar, me mande:
- a lista de arquivos alterados;
- o resultado do build.


 e pode subir na minha branch que estavmaos trabalhando

### Claude · 19/11 09:01

Começo pelo build de partida (em segundo plano) e pela leitura dos arquivos indicados:
`[ferramenta: Bash — Run baseline backend verify]`  `[ferramenta: Bash — Find IGDB/RAWG mentions and references to the pending doc]`  `[ferramenta: Bash — Read the CML proxy section, stories and glossary entries]`

### Claude · 19/11 09:02

O build de partida segue rodando. Enquanto isso, faço a **tarefa 1** (só textos). Primeiro P5 (Steam):
`[ferramenta: Bash — Align F-01 external base texts to Steam]`

### Claude · 19/11 09:02

Agora P7 (imagens do fórum), P9 (médias) e P10 (desenvolvedora) nos textos:
`[ferramenta: Bash — Apply P7, P9 and P10 text changes]`

### Claude · 19/11 09:02

Agora removo as referências às pendências no `front-paridade`, no checklist e na declaração de IA, e apago o `pendencias.md`:
`[ferramenta: Bash — List remaining references to pending items]`  `[ferramenta: Bash — Read the declaration sentence context]`  `[ferramenta: Bash — Remove pending references and delete the pending doc]`

### Claude · 19/11 09:02

Agora o cenário da P10. Vejo o caso de uso de desativar desenvolvedora:
`[ferramenta: Bash — Read the developer deactivation use case and helpers]`  `[ferramenta: Bash — Check whether developer listing filters out inactive ones]`  `[ferramenta: Bash — Add the developer deactivation scenario and run Cucumber]`

### Claude · 19/11 09:04

Cenário novo passando (237). Limpo os nomes qualificados, regero o PDF e valido o CML:
`[ferramenta: Bash — Tidy imports, regenerate PDF and validate CML]`

### Claude · 19/11 09:04

CML com 0 erros. Commit da tarefa 1:
`[ferramenta: Bash — Commit task 1]`

### Claude · 19/11 09:04

**Tarefa 2: Proxy de cache.** Leio a porta, o caso de uso e o adaptador da Steam:
`[ferramenta: Bash — Read the screenshot port, use case and Steam adapter]`  `[ferramenta: Bash — Find users of the Steam screenshot adapter]`  `[ferramenta: Bash — Find files referencing the screenshot classes]`

### Claude · 19/11 09:05

Só o caso de uso usa. Escrevo o proxy, o teste e a ligação:
`[ferramenta: Bash — Add the cache proxy, wiring, config and unit test]`

### Claude · 19/11 09:06

Os 5 testes do proxy e o ArchUnit passaram. Commit da tarefa 2:
`[ferramenta: Bash — Commit the cache proxy]`

### Claude · 19/11 09:06

**Tarefa 3: responsáveis pelos padrões.** Leio as tabelas atuais:
`[ferramenta: Bash — Read the patterns tables and member tables]`

### Claude · 19/11 09:06

A tabela de integrantes do README e a coluna "Resp." da matriz batem com a divisão oficial. Atualizo os padrões no README, no checklist e no comentário do CML:
`[ferramenta: Bash — Locate the Proxy rows to extend]`  `[ferramenta: Bash — Update pattern owners in README, checklist and CML]`

### Claude · 19/11 09:06

Atualizo a contagem de cenários (F-01 tem 14 agora, total 258) e o item 5 do checklist, valido o CML e rodo o `verify` final:
`[ferramenta: Bash — Update counts, validate CML and run final verify]`

### Claude · 19/11 09:08

Build final verde. Commit da tarefa 3 e push na `chore/entrega-final`, que atualiza o PR #34:
`[ferramenta: Bash — Commit task 3 and push the branch]`

### Claude · 19/11 09:08

Atualizo também a descrição do PR #34, que ainda pedia "responsável pelo Iterator" e "decidir P5, P7, P9 e P10":
`[ferramenta: Bash — Update the PR description]`

### Claude · 19/11 09:08

Fiz as três tarefas em commits separados na `chore/entrega-final` e subi a branch; o PR #34 já mostra as mudanças e a descrição foi atualizada.

**Resultado do build:** `./mvnw verify` passou com 399 testes e nenhuma falha. Isso inclui o `CapturasEmCacheTest` (5 testes), o Cucumber com 237 testes sem nenhum pulado e o `ArquiteturaTest` (7 regras). Não sobrou nenhum `@pendente`, e o CML continua com 0 erros no Context Mapper.

**Duas coisas saíram diferentes do que o prompt pedia:**
- **P10, desenvolvedora:** o prompt diz que a desenvolvedora desativada "sai das consultas", mas o código não faz isso. A listagem devolve todas, com o campo `ativa`. Como a regra era seguir o código, o cenário e os textos dizem que ela fica inativa, deixa de aceitar cadastro manual de jogos e mantém os jogos no catálogo.
- **Proxy de cache:** o `SteamCapturas` engolia a falha da Steam e devolvia lista vazia, que o cache guardaria por 24 h. Mudei para ele lançar a falha. O proxy então devolve a entrada vencida ou, sem nenhuma entrada, a lista vazia de antes. A página se comporta como antes.

**O que não alterei:**
- O `docs/diagnostico.md` ainda cita `IgdbGateway`, porque é o retrato de 17/11 e não um entregável. Nos entregáveis não sobrou "IGDB" nem "RAWG".
- O registro `interacoes/marina-claude-code-2026-11-17.md` ficou intacto, como pedido.

**Arquivos alterados:**

| Tarefa | Arquivos |
|---|---|
| 1. Pendências | `entregaveis/historias/historias_game_tracker.txt`, `entregaveis/dominio/descricao_do_dominio.md` e `.pdf` (regerado), `entregaveis/cml/game_tracker.cml`, `entregaveis/ia/declaracao_uso_ia.md`, `backend/src/test/resources/features/f01_catalogo_jogos.feature`, `backend/src/test/java/.../bdd/PassosCatalogo.java`, `docs/checklist-entrega.md`, `docs/front-paridade.md`; **removido** `docs/pendencias.md` |
| 2. Proxy de cache | **novos** `aplicacao/catalogo/CapturasEmCache.java`, `infraestrutura/configuracao/CatalogoConfig.java`, `test/.../catalogo/CapturasEmCacheTest.java`; alterados `infraestrutura/persistencia/catalogo/SteamCapturas.java` e `application.properties` (`app.catalogo.capturas-cache-validade=PT24H`) |
| 3. Responsáveis | `README.md`, `docs/checklist-entrega.md`, `entregaveis/cml/game_tracker.cml` |

As tabelas de integrantes do README e a coluna "Resp." da matriz já batiam com a divisão oficial. Os servidores locais continuam rodando, mas ainda com o código de antes destas mudanças. Se quiser testar o proxy, eu os reinicio.

### Marina · 19/11 09:12

ja deu push na minha branch do mr?
`[ferramenta: Bash — Confirm the branch and PR are up to date]`  `[ferramenta: Bash — Compare local and remote heads and PR]`

### Claude · 19/11 09:12

Sim, o push está feito. A `chore/entrega-final` no GitHub aponta para o mesmo commit que a sua máquina (`eb218d5`), e o PR #34 continua aberto com os 19 commits, incluindo os três de hoje (pendências, proxy de cache e responsáveis pelos padrões).

PR: https://github.com/marinaghoffmann/ProjetoRequisitos/pull/34

### Marina · 19/11 09:12

me diga qyem ficou com quais padroes pfv

### Claude · 19/11 09:12

Cada integrante ficou com pelo menos um padrão, e os seis padrões aparecem no projeto:

| Integrante | Padrões | Onde está no código |
|---|---|---|
| **Caio** | Proxy (de cache) | `CapturasEmCache`, cache das capturas da Steam (F-01) |
| **Lavínia** | Strategy | `SimilaridadeStrategy`, critérios de similaridade (F-10) |
| **Bruno** | Decorator | `SpoilerMascaradoDecorator`, spoiler do Journal (F-15) |
| **Henrique** | Template Method, Decorator, Iterator | `FluxoAcaoModerativa` (F-14), `ConteudoRemovidoDecorator` (F-14) e `IteradorDeRespostas`, respostas encadeadas do fórum (F-13) |
| **Davi** | Observer | `ObservadorEventosPlataforma` e `ObservadorEstatisticaJogo`, timeline e estatísticas (F-16 e F-17) |
| **Marina** | Strategy, Proxy, Template Method | `EstrategiaDePagamento` (F-20), `ConversasDoParticipante`, proxy de proteção do chat (F-19), e `RotinaDePrazo`, rotinas de prazo (F-19 e F-20) |

Quem ficou com cada padrão:
- **Strategy:** Lavínia e Marina.
- **Observer:** Davi.
- **Proxy:** Caio e Marina.
- **Template Method:** Henrique e Marina.
- **Decorator:** Bruno e Henrique.
- **Iterator:** Henrique.

Essa mesma tabela está no README, logo abaixo de "Padrões de projeto", e na seção 3 do `docs/checklist-entrega.md`.
