# Marina Hoffmann · Claude Code · 17/11/2026: elevar e organizar o projeto para a entrega

Exportação da sessão `934355ec` do Claude Code (VS Code), gerada a partir do histórico local. Mostra as mensagens da Marina e as respostas do Claude; as chamadas de ferramenta aparecem em uma linha, sem a saída. Horários de Brasília. Exportada durante a própria sessão, até o pedido desta exportação.

### Marina · 17/11 22:25

# Prompt — Elevar e organizar o projeto Game Tracker

> Cole tudo abaixo no Claude Code (ou outra IA com acesso ao repositório), aberto na raiz do repositório `ProjetoRequisitos`.
> O projeto PetCollar (`PetCollar-main/`) deve estar disponível ao lado, só para consulta.

---

## Contexto

Você vai trabalhar no **Game Tracker**, um projeto em grupo da disciplina de Requisitos/Projeto de Software da CESAR School. É um sistema web no estilo "Letterboxd de jogos", com:
- catálogo;
- reviews;
- biblioteca pessoal;
- journal;
- fórum;
- marketplace.

Stack:
- **Backend:** Java 21, Spring Boot 4, JPA, PostgreSQL (H2 no perfil `h2`), Cucumber 7 e ArchUnit, em `backend/`.
- **Frontend:** Angular, em `frontend/`.
- **Entregáveis:** documentação em `entregaveis/`.

O objetivo é **elevar a qualidade do projeto e organizá-lo para a entrega final**, cumprindo 100% dos requisitos do professor. Use como referência de arquitetura e organização o projeto **PetCollar**, da mesma disciplina, que já foi aprovado. Leia nele:
- `CLAUDE.md` (padrão de código);
- `Checklist.md` (checklist de entrega);
- `pom.xml` (multi-módulo);
- `docker-compose.yml`;
- `README.md`.

O PetCollar é **referência, não molde a copiar**. Mantenha o que o Game Tracker já faz melhor:
- ArchUnit validando as camadas;
- `RegraDeNegocioException` com 422 e `ProblemDetail`;
- steps do Cucumber integrados ao Spring.

## Requisitos do professor (fonte da verdade)

1. Todos os artefatos (código, documentação, modelos etc.) publicados no GitHub. O repositório deve ser público, ou privado com acesso ao usuário **@profsauloaraujo**.
2. Java. Tecnologias sugeridas: Spring Boot, JPA, Angular ou Vaadin.
3. Artefatos:
   - descrição do domínio usando a **linguagem onipresente**;
   - **mapa de histórias do usuário**;
   - **protótipos de alta fidelidade**;
   - **modelo(s) dos subdomínios** com o Context Mapper (arquivo `.cml`);
   - **cenários de teste BDD**;
   - **automação dos cenários BDD com Cucumber**.
4. DDD nos níveis **preliminar, estratégico, tático e operacional**, e **arquitetura limpa**.
5. **4 ou mais** padrões de projeto dentre: Iterator, Decorator, Observer, Proxy, Strategy, Template Method.
6. Camada de **persistência com mapeamento objeto-relacional** (JPA).
7. Camada de **apresentação web**.
8. **IA:** entregar uma declaração de não uso ou, caso contrário, as interações com as IAs.

## Estado atual (já levantado, confirme antes de agir)

**Arquitetura.** O backend é um módulo Maven único, organizado em pacotes por camada e por contexto:
- `com.g4.game_tracker_backend.{dominio, aplicacao, infraestrutura, apresentacao}.<contexto>`.
- O domínio está livre de Spring e JPA.
- O `ArquiteturaTest` (ArchUnit) garante as regras de camada.
- A camada `aplicacao` usa anotações Spring (`@Component`, `@EventListener`, `@Transactional`). O PetCollar mantém a aplicação sem Spring e faz o wiring em `@Configuration` na infraestrutura.

**Funcionalidades (numeração oficial F-01 a F-21, de `entregaveis/historias_game_tracker.txt`).**
- **Com BDD ativo:** F-01, F-02, F-04, F-10, F-11, F-13, F-16, F-17, F-18, F-19, F-20, F-21 e T02 (autenticação).
- **Com `@pendente` nos `.feature`:** F-06 (wishlist), F-07 (currently playing), F-08 (perfil/favoritos), F-12 (lançamentos), F-14 (moderação) e F-15 (journal manual).
  - Atenção: F-07 já tem código (`JogandoAgora`, casos de uso, tela `jogando-agora`).
  - O `f01_catalogo_jogos.feature` também tem `@pendente` em algum cenário, mesmo com `PassosCatalogo` implementado.
  - Verifique caso a caso o que falta de verdade.

**Padrões de projeto já em código.**
- **Strategy:** `SimilaridadeStrategy` (F-10) e `EstrategiaDePagamento` (F-20).
- **Observer:** `ObservadorEventosPlataforma` (F-16), via eventos do Spring.

Faltam pelo menos 1, e o ideal é chegar a **6 distintos** (um por integrante, como no checklist do PetCollar).

**Entregáveis.**
- Já existem: domínio (`.md` e `.pdf`), mapa (`.png` e `.pdf`), CML, contrato do anúncio e histórias.
- O `prototipo.txt` aponta para o link de **edição** do Figma Make. Falta o link público publicado (`*.figma.site`).
- **Não existe nada sobre IA** (nem declaração, nem interações).

**Infra e repositório.**
- O `docker-compose.yml` sobe só o Postgres.
- Existe um **`.env.backup` versionado com segredos** (chave JWT e senha de admin).
- A pasta `backend/uploads/` tem imagens versionadas.

## Como trabalhar

- **Não reescreva o projeto.** Evolua o que existe, em passos pequenos e verificáveis. O projeto é em grupo e há código de vários integrantes.
- Trabalhe em uma branch (`chore/elevar-entrega`) com commits no padrão do `CONTRIBUTING.md` (`tipo(escopo): descrição`). Faça um commit por tarefa lógica.
- Rode `./mvnw verify` (em `backend/`) e `npm test` e `npm run build` (em `frontend/`) **antes de começar** e **depois de cada fase**. Nunca termine uma fase com o build vermelho.
- Código, nomes, mensagens e testes em **português**, com a linguagem onipresente do glossário (`entregaveis/dominio/descricao_do_dominio.md`).
- Não invente regras de negócio. A fonte é `historias_game_tracker.txt` e os `.feature`. Se uma regra estiver ambígua, registre a dúvida em `docs/pendencias.md` e siga a leitura mais conservadora.
- **Não invente conteúdo de entregáveis.** Não crie links de Figma, interações com IA nem prints. Crie a estrutura e marque com `TODO(grupo)` o que só o grupo pode preencher.
- Ao final de cada fase, atualize o `docs/checklist-entrega.md` (ver Fase 6).

---

## Fase 0 — Diagnóstico (não altere código ainda)

1. Leia o `CLAUDE.md` e o `Checklist.md` do PetCollar e compare com o `CONTRIBUTING.md` e o `README.md` do Game Tracker.
2. Rode os builds e registre o resultado:
   - testes que passam e falham;
   - cenários Cucumber executados;
   - cenários pulados por `@pendente`.
3. Monte uma **matriz funcionalidade × camada** (F-01 a F-21 e T02) com as colunas: Domínio, Caso de uso, JPA, Controller, Tela Angular, `.feature`, Steps, Cenários passando.
4. Liste as violações de arquitetura que o ArchUnit **não** pega:
   - regra de negócio em controller ou em entidade JPA;
   - agregado referenciando outro por objeto em vez de Id;
   - `@ManyToOne` cruzando agregados;
   - setters públicos em entidades de domínio;
   - DTO expondo objeto de domínio.
5. Salve tudo em `docs/diagnostico.md` e me mostre um resumo antes de seguir.

## Fase 1 — Higiene do repositório

- Remova o `.env.backup` do versionamento e adicione `.env*` (exceto `.env.example`) ao `.gitignore`.
- Preencha o `.env.example` com as chaves **sem valores reais**.
- Avise no resumo final que a chave JWT e a senha de admin **devem ser trocadas**, porque já estão no histórico do Git.
- Tire `backend/uploads/` do versionamento (mantenha só um `.gitkeep`). Se as imagens forem dados de exemplo usados pelo seed, mova-as para `backend/src/main/resources/seed/` e ajuste o seed.
- Crie um `docker-compose.yml` que suba **Postgres, backend e frontend** com um comando, como no PetCollar:
  - Dockerfile multi-stage no backend;
  - Nginx servindo o build do Angular com proxy de `/api`;
  - healthcheck do Postgres;
  - variáveis vindas do `.env`.

## Fase 2 — Arquitetura limpa e DDD mais explícitos

**1. Camada de aplicação sem framework.** Siga o PetCollar:
- remova `@Component`, `@Service` e `@EventListener` de `aplicacao`;
- registre os casos de uso como `@Bean` em classes `XxxConfig` (`@Configuration`) dentro de `infraestrutura/configuracao`, uma por contexto;
- a transação fica no adapter ou num decorator de caso de uso;
- para o Observer da F-16, crie no domínio uma porta `PublicadorDeEventos` com um `ObservadorDeEvento<T>`, implemente-a na infraestrutura em cima do `ApplicationEventPublisher` e mantenha o comportamento atual (mesma transação, RN 1 da F-16);
- acrescente ao `ArquiteturaTest` a regra "`aplicacao` não depende de `org.springframework..`" e só a ative quando a migração estiver completa.

**2. Táticas DDD.** Revise os agregados contra o padrão do PetCollar (`CLAUDE.md` §4):
- identidade por VO (`XxxId` com `gerar()` e `de()`);
- validação no construtor;
- transições de estado protegidas;
- construtor de reconstituição comentado;
- coleções imutáveis;
- referências entre agregados apenas por Id.

Corrija só onde houver desvio real. Não renomeie convenções que o grupo já usa de forma consistente (por exemplo, `XxxRepositorio` sem o prefixo `I`).

**3. Estratégico.** Confira se cada `BoundedContext` do `game_tracker.cml` corresponde a um pacote real e vice-versa. Ajuste o CML ou o código para ficarem iguais, e documente no `README` a tabela contexto → pacote → funcionalidades. Revise o `ContextMap`:
- relações U/D, ACL, OHS/PL e Shared Kernel coerentes com as dependências reais (por exemplo, a `PerfilJogoGateway` da F-10 é uma ACL sobre o catálogo);
- o CML precisa abrir no Context Mapper sem erros.

**4. (Opcional, só com tudo verde.)** Migrar para Maven multi-módulo por camada, como no PetCollar (`dominio`, `aplicacao`, `infraestrutura`, `apresentacao-backend`), para que o compilador também garanta a regra de dependência.
- Antes de fazer, avalie custo e risco e me pergunte.
- Se não fizer, justifique no `README` que o ArchUnit cumpre esse papel.

## Fase 3 — Funcionalidades pendentes e BDD

Para cada funcionalidade `@pendente` (F-06, F-07, F-08, F-12, F-14, F-15), complete a fatia vertical:
- domínio;
- caso de uso;
- JPA (`XxxJpa` com `fromDomain`/`toDomain`, Id e enums como `String`);
- controller com DTOs `record`;
- tela Angular.

Depois **remova o `@pendente`** e faça os cenários passarem. Use os padrões que já existem no projeto:
- passos em `bdd/PassosXxx`;
- chamadas por `contexto.executar(...)`;
- mensagens conferidas pelo step comum de `PassosComuns`;
- nenhuma outra `@CucumberContextConfiguration`.

Garanta que **todo** `.feature` tenha no mínimo 3 cenários: caminho feliz, regra de negócio que bloqueia e um caso de borda. Os cenários devem estar em português, ligados às RNs das histórias.

Não mexa no comportamento das funcionalidades F-18, F-19 e F-20 (marketplace), que já estão completas. Só refatore o que a Fase 2 exigir.

## Fase 4 — Padrões de projeto (mínimo 4, meta 6)

Implemente em **código Java real**, resolvendo um problema real do domínio e com teste. Mantenha os que existem e acrescente, por exemplo:

| Padrão | Onde faz sentido no Game Tracker | Observação |
|---|---|---|
| Strategy | `SimilaridadeStrategy` (F-10), `EstrategiaDePagamento` (F-20) | já existe |
| Observer | Timeline automática do journal (F-16) | já existe; deixar o domínio independente do Spring (Fase 2) |
| Template Method | Fluxo comum de moderação ou denúncia (F-14), ou um `CasoDeUsoTransacional` abstrato com `validar() → executar() → publicarEventos()` | escolha o que remover mais duplicação real |
| Decorator | Decorar casos de uso com transação, auditoria ou log (`CasoDeUsoComTransacao`), ou decorar o cálculo de preço/frete do checkout | substitui `@Transactional` espalhado |
| Proxy | Proxy de cache e limite de chamadas na importação da Steam/API externa (F-01), ou proxy de autorização nos casos de uso administrativos | o cliente da API externa já existe na infraestrutura |
| Iterator | Percorrer a timeline ou a paginação do catálogo e do fórum com um iterador do domínio (`Pagina`) sem expor a lista interna | só se ficar natural |

Documente cada padrão no `README` (seção "Padrões de projeto") com:
- o problema que ele resolve;
- as classes envolvidas, com caminho;
- a funcionalidade e o integrante responsável (`TODO(grupo)` se não souber).

Coloque um comentário curto na interface ou classe principal de cada padrão.

## Fase 5 — Apresentação web

- Toda funcionalidade F-01 a F-21 precisa de pelo menos **uma tela funcional** que exercite o caminho feliz.
- Erros 4xx da API devem aparecer de forma legível (o interceptor `ErroApi` já existe; garanta que todas as telas usam).
- Revise a navegação: menu com todos os contextos, rotas protegidas por papel e estados de vazio e de carregamento.
- Rode `npm run build` sem erros e teste manualmente os fluxos principais com o backend no ar.

## Fase 6 — Entregáveis e organização final

**1. Estrutura `entregaveis/`, alinhada ao PetCollar.**

```
entregaveis/
  dominio/       descricao_do_dominio.md + .pdf  (glossário da linguagem onipresente atualizado)
  mapa/          mapa_historias_usuario.pdf + .png
  prototipo/     prototipo.md  (link PÚBLICO *.figma.site + lista de telas por funcionalidade)
  cml/           game_tracker.cml
  historias/     historias_game_tracker.txt
  contratos/     contrato_anuncio.md
  ia/            declaracao_uso_ia.md + interacoes/ (ver item 3)
  apresentacao/  slides em PDF (TODO(grupo))
```

**2. Descrição do domínio.** Confira se todo termo usado em classes do domínio está no glossário, e se todo termo do glossário aparece no código ou no CML. Liste as divergências e corrija nos dois sentidos.

**3. IA.** Como o grupo usou IA, crie `entregaveis/ia/declaracao_uso_ia.md` com:
- ferramentas usadas;
- em quais artefatos e fases;
- como o resultado foi revisado;
- responsáveis.

Crie também `entregaveis/ia/interacoes/` com um `README.md` explicando o formato:
- um arquivo por integrante e ferramenta, com data;
- link compartilhado ou exportação da conversa.

**Não gere interações fictícias.** Deixe `TODO(grupo)` para cada integrante anexar as suas. Inclua esta própria sessão como exemplo de registro (resumo do que foi pedido e do que foi feito).

**4. README da raiz**, no estilo do PetCollar:
- sobre o projeto;
- funcionalidades por contexto;
- links para cada entregável;
- como rodar (Docker e local);
- contas de teste;
- arquitetura (diagrama das camadas e regra de dependência);
- DDD nos 4 níveis, com onde cada um aparece;
- padrões de projeto;
- como rodar os testes BDD e onde ver o relatório;
- integrantes.

Mova o detalhamento de endpoints por funcionalidade para `docs/api.md`, para o README ficar navegável.

**5. `docs/checklist-entrega.md`.** Uma tabela requisito do professor → status → evidência (caminho do arquivo ou classe). Inclua também a matriz funcionalidade × camada da Fase 0, atualizada.

**6. Último item do checklist.** Lembrar o grupo de:
- conferir que o repositório está público ou com acesso para **@profsauloaraujo**;
- publicar o Figma Make;
- trocar os segredos vazados.

## Critério de pronto

- `./mvnw verify` verde, com **nenhum** `@pendente` restante e todos os cenários Cucumber executados e passando. O relatório fica em `backend/target/cucumber-relatorio.html`.
- `npm test` e `npm run build` verdes.
- `docker compose up --build` sobe banco, API e frontend, e os fluxos principais funcionam no navegador.
- ArchUnit verde, incluindo a regra nova da camada de aplicação, se a migração da Fase 2 foi concluída.
- No mínimo 4 padrões distintos documentados e testados (meta: 6).
- CML coerente com os pacotes e abrindo sem erros no Context Mapper.
- `docs/checklist-entrega.md` com todos os requisitos marcados ou com `TODO(grupo)` explícito para o que depende de pessoas.

Ao terminar, me entregue:
- um resumo do que mudou por fase;
- o que ficou como `TODO(grupo)`;
- os riscos que você identificou.

### Claude · 17/11 22:25

I'll start with Phase 0 (diagnosis, no code changes) and stop for your review afterwards, as the prompt asks.
`[ferramenta: Bash — List repo structure and sibling folders]`

### Claude · 17/11 22:25

The PetCollar folder isn't next to the repo. Let me find it.
`[ferramenta: Bash — Search for the PetCollar reference project]`  `[ferramenta: Bash — Inspect PetCollar folder contents]`  `[ferramenta: Bash — Read PetCollar CLAUDE.md]`  `[ferramenta: Bash — Read PetCollar checklist, compose, structure]`

### Claude · 17/11 22:26

Now the Game Tracker side. Let me read CONTRIBUTING, the README, and the backend layout.
`[ferramenta: Bash — Read contributing guide, gitignore, compose, tracked secrets]`  `[ferramenta: Bash — Read backend pom and directory tree]`

### Claude · 17/11 22:26

Kicking off the baseline backend build in the background while I keep reading.
`[ferramenta: Bash — Run baseline backend verify build]`  `[ferramenta: Bash — List deliverables, features and BDD step classes]`  `[ferramenta: Bash — Extract feature headings from stories file]`  `[ferramenta: Bash — Count scenarios and @pendente tags per feature]`  `[ferramenta: Bash — Show feature titles and F-01 pending scenarios]`

### Claude · 17/11 22:26

Now the per-layer inventory for the matrix.
`[ferramenta: Bash — List backend classes grouped by layer and package]`  `[ferramenta: Bash — List frontend files, routes and spec count]`

### Claude · 17/11 22:26

Let me look at the pending features against existing code (F-07 and F-08 seem partially implemented).
`[ferramenta: Bash — Read F-07 feature and stories for F-07/F-08]`  `[ferramenta: Bash — Read F-07 currently-playing implementation]`

### Claude · 17/11 22:26

F-07 is mostly there but diverges from its `.feature` (date only, not date+time; different refusal message; no public-profile query). Now the cross-cutting architecture checks.
`[ferramenta: Bash — Grep framework usage and JPA relations by layer]`  `[ferramenta: Bash — Grep setters, ids, domain types in presentation]`  `[ferramenta: Bash — Find cross-aggregate object refs and DTOs exposing domain]`

### Claude · 17/11 22:26

Domain-side aggregates all reference each other by `UUID` — clean. The baseline build finished; let me read its results.
`[ferramenta: Bash — Summarize baseline Maven test results]`

### Claude · 17/11 22:27

Backend baseline: **BUILD SUCCESS**, 305 tests, 0 failures; BDD 211 scenarios, 157 run, 54 skipped. Now the frontend baseline.
`[ferramenta: Bash — Check frontend scripts and dependencies]`  `[ferramenta: Bash — Run frontend tests and production build]`

### Claude · 17/11 22:27

Frontend baseline: 5 test files / 10 tests passing; build OK with 5 style-budget warnings. Next, the CML vs packages comparison.
`[ferramenta: Bash — Extract CML contexts, map and relationships]`  `[ferramenta: Bash — Read CML context map tail and search pattern classes]`  `[ferramenta: Bash — Read ArchUnit rules, listeners, controller logic]`  `[ferramenta: Bash — Inspect conditionals in controllers]`  `[ferramenta: Bash — Check catalog JPA relations, wishlist and profile code]`  `[ferramenta: Bash — Check wishlist source wiring and uploads usage]`  `[ferramenta: Bash — Inspect journal and user domain methods]`  `[ferramenta: Bash — Check journal manual endpoints, README sections, authors]`

### Claude · 17/11 22:28

Nearly done with diagnosis: I'm writing `docs/diagnostico.md` now, then I'll summarize and stop for your go-ahead.
`[ferramenta: Bash — Compare current branch with origin/main]`  `[ferramenta: Write — diagnostico.md]`

### Claude · 17/11 22:29

A Fase 0 terminou. Não mudei código: o único arquivo novo é [docs/diagnostico.md](docs/diagnostico.md), que ainda não foi commitado. Parei aqui, como o prompt pede.

## Resumo do diagnóstico

**Builds de partida: tudo verde.**
- Backend (`./mvnw verify`): 305 testes, 0 falhas. Dos 211 cenários Cucumber, 157 rodam e passam e 54 são pulados por `@pendente`.
- Frontend: os 10 testes passam e o build sai com 5 avisos de tamanho de SCSS.

**Numeração.** As histórias definem 18 funcionalidades. F-03, F-05 e F-09 não existem. O prompt esqueceu a F-11 (zerado), que já está completa. O commit `feat(f8)` na verdade é a F-11.

**Funcionalidades: 13 de 18 completas.**
- **Faltam inteiras, sem nenhuma linha de código:** F-06 (wishlist), F-12 (lançamentos) e F-14 (moderação).
- **Parciais:**
  - F-15: o domínio já tem `criarManual` e `editar`, mas faltam caso de uso, endpoint e tela.
  - F-08: falta o essencial, que são os favoritos com slots de 1 a 4.
  - F-07: o código existe, mas diverge do `.feature`. Guarda só a data (a RN 3 pede data e hora), a mensagem de recusa é diferente e não há consulta do perfil público.
  - F-01: dois cenários da RN 3 (exclusão lógica) estão pendentes.

**Arquitetura: o ArchUnit está verde, mas não pega estes desvios:**
- **Camada de aplicação com Spring:** 93 arquivos, com 63 `@Service` e 58 `@Transactional`.
- **`JogoJpa` cruza agregados:** usa `@ManyToOne` e `@ManyToMany` para `Desenvolvedora` e `Genero`. No domínio, as referências já são por Id.
- **Regra de negócio em controller:** o limite de 5 MB e a checagem do tipo de imagem do fórum ficam no `ImagensDoForumController`.
- **Fora isso, o domínio está limpo:** sem setters, agregados ligados por `UUID` e sem framework.

**Padrões de projeto: só 2 distintos em código** (Strategy e Observer). O CML já descreve um Template Method (`CadastroJogoTemplate`) e um Proxy da API externa para a F-01, mas nenhum dos dois existe no código. É o lugar natural para criá-los.

**CML.** Três contextos não têm código: Lançamentos, Wishlist e Moderação. Notificação não tem nem funcionalidade dona. A relação Pedidos → Estatísticas não existe no código.

**Repositório:**
- O `.env.backup` versionado tem a chave JWT e a senha de admin reais.
- As 24 imagens em `uploads/` são de testes manuais, e o seed não usa nenhuma. Vou só tirá-las do Git.
- O Henrique tem 0 commits no histórico.

## Decisões que preciso de você antes da Fase 1

1. **Ids por VO (`XxxId`).** O projeto inteiro usa `UUID` de forma consistente. Recomendo manter, porque é uma convenção do grupo, e justificar no README. Trocar seria reescrever o código de todos.
2. **Aplicação sem Spring (Fase 2.1).** Isso mexe em ~93 arquivos de todos os integrantes. Proponho fazer em commits pequenos por contexto. O `@Transactional` sairia para um Decorator `CasoDeUsoTransacional`, o que também conta como padrão na Fase 4. Posso seguir assim, ou vocês preferem limitar a mudança ao Observer da F-16 e justificar o resto?
3. **Escopo da Fase 3.** F-06, F-12 e F-14 são três contextos novos completos, cada um com domínio, JPA, API, tela e 6 a 9 cenários. É o maior bloco do trabalho. Faço todos, ou algum integrante já está com uma dessas?
4. **Branch.** Vou criar `chore/elevar-entrega` a partir da `main` atual. Se alguém já tiver começado F-06, F-12, F-14 ou F-15 em outra branch, me avise para eu não duplicar.

Confirme ou ajuste esses pontos e eu começo pela Fase 1, a higiene do repositório.

### Marina · 17/11 22:35

eu nao posso implementar funcionalidades que nao sejam as minhas, apenas refinar se ja tiver implementado mas me passe um feedback tambem do que esta faltante para eu mandar no grupo baseado nisso 


Funcionalidade 1 (Caio)
Título
Importação, cadastramento manual e gerenciamento do catálogo de jogos e desenvolvedoras
Descrição
Permite integrar o catálogo de jogos por duas origens: via busca/importação automatizada de uma API externa (ex: IGDB ou RAWG) e via cadastramento manual feito por perfis com permissão de Desenvolvedor/Criador de Jogos. Permite também criar e gerenciar o perfil institucional da desenvolvedora (biografia, site, redes, país) e que administradores realizem a edição de metadados ou remoção de jogos do catálogo local.
Entidades envolvidas
Jogo, Desenvolvedora, Genero, Usuario (com papel de Desenvolvedor ou Administrador)
RN 1
Título
evitar duplicidade por API e vínculo de origem
Descrição
Antes de persistir um jogo vindo da API externa, o sistema deve verificar se o identificador externo já existe no banco local. Se existir, executa uma atualização (update). Caso o jogo esteja sendo cadastrado manualmente por um desenvolvedor, o sistema deve validar a unicidade do título combinado com a desenvolvedora e registrar a origem do cadastro como "Manual/Criador".
RN 2
Título
vínculo obrigatório com perfil de desenvolvedora existente
Descrição
Para cadastrar um jogo manualmente sem depender de API externa, o usuário deve possuir a permissão de Desenvolvedor e estar associado a um perfil de Desenvolvedora ativo no banco. O jogo cadastrado fica automaticamente vinculado a essa desenvolvedora.
RN 3
Título
exclusão lógica e manutenção da integridade de vínculos
Descrição
A remoção de um jogo ou de um perfil de desenvolvedora realizada por um Administrador deve ser obrigatoriamente do tipo lógica (soft delete) caso existam dados vinculados (reviews, histórico no journal ou presenças em listas), preservando a integridade referencial do banco de dados relacional.
Consultas
consultar jogos do catálogo local filtrando por título, gênero, desenvolvedora, origem (API vs. Criador) ou status de ativação


Funcionalidade 2 (Lavínia)
Título
Gerenciamento completo de reviews e avaliações categoriais
Descrição
Permite que o usuário publique uma avaliação de um jogo cadastrado (com nota geral de 1 a 5, notas por categorias de Gráficos, Som, Jogabilidade, Diversão e Inovação, e texto descritivo), além de permitir que o próprio autor edite as notas e o texto da sua avaliação ou a exclua definitivamente do sistema.
Entidades envolvidas
Usuário, Jogo, Review, NotaPorCategoria
RN 1
Título
unicidade de review ativa por usuário e jogo
Descrição
Cada usuário só pode ter uma review registrada por jogo. Se o usuário tentar criar uma nova avaliação para um jogo já avaliado por ele, o sistema deve redirecioná-lo para o fluxo de edição.
RN 2
Título
restrição estrita de propriedade
Descrição
O sistema deve validar no backend se o ID do usuário autenticado é exatamente igual ao ID do autor registrado na review antes de permitir qualquer modificação ou exclusão do registro.
RN 3
Título
exclusão em cascata das notas categoriais
Descrição
Ao excluir uma review, o sistema deve remover automaticamente em cascata todas as notas por categoria vinculadas a ela (NotaPorCategoria), mantendo a integridade referencial do banco.
Consultas
consultar todas as reviews de um jogo com médias categoriais, ou consultar as reviews criadas pelo próprio usuário autenticado

Funcionalidade 3 (Lavínia)
Título
Gerenciamento completo de listas personalizadas e seus itens
Descrição
Permite que o usuário crie, edite e exclua listas temáticas (ex: "Melhores RPGs"), além de adicionar novos jogos, remover jogos existentes ou adicionar notas explicativas para cada item contido na lista.
Entidades envolvidas
Usuário, Lista, Jogo, ItemDaLista
RN 1
Título
nome de lista único por usuário
Descrição
O sistema não permite que um mesmo usuário crie duas ou mais listas com o mesmo título exato (insensível a maiúsculas e minúsculas).
RN 2
Título
impedir duplicação de jogo na mesma lista
Descrição
O sistema deve barrar qualquer tentativa de adicionar o mesmo jogo mais de uma vez dentro da mesma lista personalizada.
RN 3
Título
limite máximo de itens por lista
Descrição
Uma lista personalizada pode conter no máximo 100 jogos cadastrados. Tentativas de adicionar além desse limite devem ser bloqueadas pelo sistema.
Consultas
consultar todas as listas de um usuário com o total e a listagem detalhada dos jogos contidos em cada uma


Funcionalidade 4 (Caio)
Título
Gerenciamento da wishlist (playlist de desejados)

Descrição
Permite que o usuário adicione jogos à sua lista oficial de desejos (wishlist), defina um nível de prioridade (Alta, Média, Baixa) para cada jogo desejado e remova jogos da lista.

Entidades envolvidas
Usuário, Jogo, Wishlist, ItemWishlist

RN 1
Título
unicidade e criação automática da wishlist

Descrição
Cada usuário possui exatamente uma wishlist associada à sua conta. Se a wishlist do usuário ainda não existir no banco de dados, ela deve ser instanciada automaticamente na primeira tentativa de adição de um jogo.

RN 2
Título
bloqueio de jogo duplicado na wishlist

Descrição
O mesmo jogo não pode ser inserido mais de uma vez na wishlist do mesmo usuário.

RN 3
Título
atribuição de prioridade padrão

Descrição
Caso o usuário não especifique a prioridade ao adicionar um jogo à wishlist, o sistema deve registrar a prioridade como "Média" por padrão.

Consultas
consultar os jogos contidos na wishlist do usuário autenticado ou de outro usuário, ordenando por nível de prioridade


Funcionalidade 5 (Caio)
Título
Marcação de "Currently Playing"

Descrição
Permite que o usuário marque jogos que está jogando no momento para serem exibidos em destaque no seu perfil, altere o status de progresso (ex: "No início", "Na metade", "Perto do fim") e os remova do destaque ao concluir.

Entidades envolvidas
Usuário, Jogo, CurrentlyPlaying

RN 1
Título
limite de jogos simultâneos no "Currently Playing"

Descrição
O sistema deve limitar a no máximo 5 o número de jogos marcados ativamente como "Currently Playing" ao mesmo tempo por um usuário.

RN 2
Título
atualização automática de status concorrente

Descrição
Se o usuário tentar adicionar um 6º jogo e o limite tiver sido atingido, o sistema deve solicitar a remoção ou substituição de um dos jogos existentes antes de prosseguir com a gravação.

RN 3
Título
registro de data de início da jogatina

Descrição
Ao marcar um jogo como "Currently Playing", o sistema deve salvar a data e a hora em que o registro foi realizado.

Consultas
consultar a lista de jogos atualmente sendo jogados por um usuário para exibição em seu perfil público

Funcionalidade 6 (Bruno)
Título
Gerenciamento de jogos favoritos e personalização do perfil público
Descrição
Permite que o usuário selecione, organize e altere a ordem dos seus jogos favoritos fixados no perfil público (slots de 1 a 4), defina uma capa de perfil personalizada e edite a biografia. Permite a remoção, substituição e reordenação dos itens a qualquer momento.
Entidades envolvidas
Usuário, Jogo, JogoFavorito, PerfilPublico
RN 1
Título
limite e reordenação dos slots de favoritos
Descrição
O sistema limita a exibição a no máximo 4 jogos favoritos simultâneos. Ao adicionar ou mover um jogo favorito, o sistema deve atualizar a posição exata (slots 1 a 4) e reordenar automaticamente os demais.
RN 2
Título
unicidade de jogo por slot
Descrição
O sistema deve impedir que um mesmo jogo seja inserido em mais de um slot de favorito na conta do mesmo usuário.
RN 3
Título
sanitização da biografia e mídias do perfil
Descrição
A edição de biografia possui limite de 500 caracteres, e as URLs de imagens de capa personalizadas passam por validação de formato e extensão de mídia permitida (.png, .jpg, .webp).
Consultas
consultar os dados públicos do perfil do usuário, incluindo biografia, capa e os favoritos ordenados do slot 1 ao 4
Funcionalidade 7 (Lavínia)
Título
Engine completa de sugestão de similares e central de feedback de relevância
Descrição
Calcula e gerencia os relacionamentos de similaridade entre jogos no banco de dados com base em gêneros, tags e estúdios. Permite que usuários registrem, editem e removam seus feedbacks de relevância sobre as sugestões (ex: "Útil" ou "Não relevante") e permite que administradores ajustem manualmente o peso de pontuação das sugestões.
Entidades envolvidas
Jogo, SimilaridadeJogo, FeedbackDeSugestao, Usuário
RN 1
Título
impedir auto-similaridade e simetria de pontuação
Descrição
O sistema impede que um jogo seja sugerido a ele mesmo. A relação de similaridade é calculada de forma bidirecional no banco de dados.
RN 2
Título
recalculo dinâmico baseado no feedback da comunidade
Descrição
Cada usuário possui um único feedback por par de jogos. Se a taxa de rejeição de uma sugestão ultrapassar 15 feedbacks negativos, o algoritmo rebaixa o grau de relevância automaticamente no banco.
RN 3
Título
moderação e override manual de similaridade
Descrição
Usuários administradores podem criar ou remover manualmente conexões de similaridade direta entre dois jogos, sobrepondo o cálculo automático da engine.
Consultas
consultar os jogos similares de um determinado jogo ordenados pelo grau de pontuação de relevância e filtrar por avaliações da comunidade


Funcionalidade 8 (Bruno)
Título
Gerenciamento de registros de "zerado" e contagem de conclusões
Descrição
Permite que o usuário registre que concluiu um jogo (com data de conclusão, plataforma, tempo jogado em horas e tag de "100%/Platina"), edite as informações de um registro de conclusão existente ou exclua um registro de "zerado" do seu histórico. O sistema contabiliza e atualiza automaticamente o total de conclusões do usuário para aquele jogo.
Entidades envolvidas
Usuário, Jogo, RegistroDeConclusao
RN 1
Título
obrigatoriedade de data válida e limite temporal
Descrição
Todo registro de "zerado" exige a inclusão de uma data de conclusão válida, que não pode ser superior à data e hora atual do servidor (data futura proibida).
RN 2
Título
restrição de propriedade para alteração e exclusão
Descrição
O usuário só pode editar ou excluir registros de "zerado" vinculados ao seu próprio ID de usuário autenticado. Ao excluir um registro, o sistema deve decrementar o contador total de conclusões daquele jogo para o usuário.
RN 3
Título
validação do tempo de jogo e modo de conclusão
Descrição
O campo de horas jogadas é opcional, mas, se informado, deve ser um valor numérico positivo. A marcação de "100%/Platina" deve exigir que a flag de conclusão principal esteja ativa.
Consultas
consultar o histórico completo de conclusões de um jogo por um determinado usuário, ordenado pela data de conclusão mais recente


Funcionalidade 9 (Henrique)
Título
Gerenciamento de lançamentos futuros, agenda de alertas e pré-cadastros
Descrição
Módulo completo para cadastro, edição e exclusão de lançamentos futuros de jogos. Permite que usuários ativem ou desativem alertas de acompanhamento ("Quero jogar no lançamento"), configurem notificações e acompanhem a contagem regressiva.
Entidades envolvidas
Jogo, Usuário, InteresseEmLancamento, NotificacaoLancamento
RN 1
Título
validação de data e transição automática de status
Descrição
A inclusão de um jogo nesta categoria exige que a data prevista de lançamento seja maior que a data atual. Quando o sistema atinge a data do lançamento, o status é alterado automaticamente para "Lançado".
RN 2
Título
gestão do interesse e envio de alertas
Descrição
O usuário pode marcar ou desmarcar seu interesse no lançamento a qualquer momento. O sistema agenda notificações no banco relacional para serem disparadas 24h antes da data oficial do lançamento para os usuários inscritos.
RN 3
Título
edição de cronograma por administradores ou criadores
Descrição
Caso a data de lançamento seja adiada ou alterada, o registro no banco deve ser atualizado e gerar um log no histórico de alterações para avisar os usuários interessados.
Consultas
consultar todos os lançamentos futuros ordenados por data de lançamento, destacando o status de alerta do usuário autenticado
Complexidade
média
Funcionalidade 10 (Henrique)
Título
Gerenciamento completo do fórum de discussões (CRUD de Tópicos e Respostas Encadeadas)
Descrição
Permite que usuários criem, editem e excluam seus próprios tópicos de discussão (gerais ou atrelados a jogos) e publiquem, editem ou removam respostas dentro das threads. Inclui suporte a formatação de texto, status de tópico (Aberto, Resolvido, Encerrado) e contagem de interações.
Entidades envolvidas
Usuário, TopicoDeForum, RespostaForum, Jogo
RN 1
Título
bloqueio de alterações em tópicos encerrados
Descrição
Tópicos com status marcado como encerrado = true não permitem novas respostas, edições de conteúdo existente nem exclusões de respostas por usuários comuns.
RN 2
Título
restrição de propriedade para edição e remoção
Descrição
O usuário só pode editar ou excluir os tópicos e respostas que ele próprio publicou, com limite de tempo de até 48 horas após a publicação para edições.
RN 3
Título
atualização do histórico de atividade
Descrição
A criação, alteração ou exclusão de uma resposta atualiza automaticamente o contador total de respostas do tópico e ajusta a data da última atividade da thread.
Consultas
consultar tópicos de fórum paginados por jogo ou categoria geral, exibindo o número de respostas e a última interação
Complexidade
alta
Funcionalidade 11 (Henrique)
Título
Central de moderação, auditoria e denúncias do fórum e comentários
Descrição
Permite que moderadores e administradores analisem conteúdos denunciados, apliquem ações moderativas (ocultar, editar, mover ou excluir tópicos e respostas), encerrem discussões e registrem punições/advertências a usuários no banco.
Entidades envolvidas
Usuário, TopicoDeForum, RespostaForum, DenunciaConteudo, LogDeModeracao
RN 1
Título
permissão exclusiva de moderação e justificativa obrigatória
Descrição
Apenas usuários com papel de "Moderador" ou "Admin" podem acessar a central de moderação. Todas as ações de remoção ou ocultação exigem o preenchimento de uma justificativa textual.
RN 2
Título
auditoria e registro imutável em log
Descrição
Toda ação tomada por um moderador cria um registro imutável na tabela LogDeModeracao, registrando o ID do moderador, tipo de ação, ID do conteúdo afetado, justificativa e carimbo de data/hora.
RN 3
Título
exclusão lógica com preservação do fluxo
Descrição
A remoção de postagens por moderadores utiliza exclusão lógica (soft delete), substituindo o texto por uma mensagem de sistema (ex: "Esta postagem foi removida por violar as diretrizes"), mantendo a árvore de respostas coesa.
Consultas
consultar a fila de denúncias pendentes e o histórico do log de moderação do sistema
Complexidade
alta
Funcionalidade 12 (Bruno)
Título
Gerenciamento do Journal individual (Diário de Bordo do Jogador)
Descrição
Permite ao usuário criar, consultar, e
ditar e excluir anotações pessoais do seu diário de jogo (journal). O usuário pode associar a anotação a um jogo, anexar imagens da sessão, atribuir tags personalizadas, definir a data da jogatina e marcar sinalizações de spoiler.
Entidades envolvidas
Usuário, Jogo, EntradaDeJournal, AnexoJournal
RN 1
Título
restrição de propriedade do diário
Descrição
O usuário possui acesso exclusivo para alterar ou excluir as entradas registradas no seu próprio journal.
RN 2
Título
gerenciamento de anexos e mídias
Descrição
Cada entrada de journal pode conter no máximo 3 imagens anexadas. Ao editar ou excluir uma entrada, o sistema deve atualizar ou apagar os arquivos vinculados na tabela AnexoJournal.
RN 3
Título
controle e mascaramento de spoilers
Descrição
Entradas marcadas com a tag contem_spoiler = true são salvas com sinalização específica no banco e exigem ação explícita de clique do leitor para exibição no perfil público.
Consultas
consultar as entradas de journal do usuário filtrando por jogo, tag ou intervalo de datas
Complexidade
média
Funcionalidade 13 (Davi)
Título
Módulo de automação de linha do tempo e integração de eventos no Journal
Descrição
Atua como um barramento de eventos interno no banco de dados para gerar, atualizar ou cancelar automaticamente entradas no Journal do usuário com base nas suas ações na plataforma (avaliações criadas, metas alcançadas, compras no marketplace ou jogos zerados).
Entidades envolvidas
Usuário, EntradaDeJournal, EventoPlataforma, Review, RegistroDeConclusao, AnuncioMarketplace
RN 1
Título
atomicidade na gravação de eventos
Descrição
A geração da entrada automática de journal ocorre dentro da mesma transação de banco de dados da ação geradora. Em caso de erro na ação principal, o registro automático do journal sofre rollback.
RN 2
Título
sincronização de alterações e exclusões
Descrição
Se o usuário excluir a ação de origem (ex: excluir um registro de "zerado"), a entrada automática correspondente gerada no journal deve ser removida ou atualizada em cascata pelo sistema.
RN 3
Título
bloqueio de edição manual em entradas de sistema
Descrição
Entradas marcadas com tipo_origem = AUTOMATICO não podem ter seu texto principal alterado manualmente pelo usuário no journal.
Consultas
consultar a linha do tempo unificada do usuário integrando entradas manuais e eventos automáticos de sistema

Funcionalidade 14 (Davi)
Título
Engine de agregação de estatísticas e métricas da comunidade para jogos
Descrição
Calcula, atualiza e consolida dinamicamente no banco de dados os indicadores estatísticos globais de cada jogo: médias gerais, notas por categoria (Gráficos, Som, Jogabilidade, Diversão, Inovação), quantidade total de conclusões, presença em wishlists e volume de negociações no marketplace.
Entidades envolvidas
Jogo, Review, RegistroDeConclusao, Wishlist, AnuncioMarketplace, EstatisticaJogo
RN 1
Título
recalculo disparado por eventos
Descrição
Sempre que uma review, registro de conclusão ou transação no marketplace for criada, editada ou excluída, os valores agregados na tabela EstatisticaJogo devem ser recalculados para o jogo correspondente.
RN 2
Título
precisão e arredondamento numérico
Descrição
Todas as médias aritméticas e percentuais calculados pela engine devem ser gravados no banco relacional com precisão fixa de duas casas decimais.
RN 3
Título
regra de elegibilidade para amostragem pública
Descrição
As estatísticas públicas do jogo só são exibidas no frontend se houver no mínimo 3 avaliações ativas no sistema, evitando distorções nas métricas.
Consultas
consultar a ficha de estatísticas consolidadas de um jogo para exibição na página principal do produto

Funcionalidade 15 (Caio)
Título
Gerenciamento completo de anúncios do Marketplace (Anunciar, Editar, Pausar e Excluir)
Descrição
Permite que os usuários cadastrem jogos físicos ou digitais da sua coleção para venda ou troca. O usuário cadastra título, estado de conservação (Novo, Usado, Excelente, Com marcas), preço, fotos do produto real, tipo de negociação (Venda, Troca ou Ambos) e localidade para envio. Permite edição de valores, pausa de anúncio e exclusão.
Entidades envolvidas
Usuário, Jogo, AnuncioMarketplace, FotoAnuncio
RN 1
Título
obrigatoriedade de vínculo com o catálogo e fotos do item
Descrição
Todo anúncio precisa obrigatoriamente estar vinculado a um jogo cadastrado no catálogo do sistema e conter pelo menos 1 foto real do produto anexada.
RN 2
Título
gestão do ciclo de vida do anúncio
Descrição
O anúncio pode assumir os status: Ativo, Pausado, Em Negociação, Vendido ou Cancelado. Apenas o proprietário pode alterar o preço ou o status do seu anúncio.
RN 3
Título
validação de preço e taxa de publicação
Descrição
O valor anunciado deve ser numérico e superior a zero. Ao alterar um anúncio para o status Vendido, o anúncio deixa de aparecer nas buscas públicas do marketplace.
Consultas
consultar anúncios do marketplace filtrando por jogo, faixa de preço, estado de conservação, tipo de negociação (Venda/Troca) e região

Funcionalidade 16 (Marina)
Título
Chat interno para negociação e propostas entre comprador e vendedor
Descrição
Permite a troca de mensagens em tempo real/assíncronas entre o comprador interessado e o vendedor a partir de um anúncio específico do marketplace. Permite o envio de mensagens, propostas formais de valor/troca (ex: "Ofereço R$ 120,00" ou "Troco pelo jogo X") e aceite/recusa da proposta dentro da janela do chat.
Entidades envolvidas
AnuncioMarketplace, ConversaChat, MensagemChat, PropostaNegociacao, Usuário
RN 1
Título
vinculação da conversa ao anúncio ativo
Descrição
Uma conversa de negociação só pode ser iniciada a partir de um anúncio com status Ativo. O sistema impede a criação de conversas duplicadas entre os mesmos dois usuários para o mesmo anúncio.
RN 2
Título
formalização e bloqueio de propostas
Descrição
Ao enviar uma proposta formal no chat, o status da proposta fica como Pendente. Se o vendedor aceitar, a proposta é marcada como Aceita, o sistema reserva o item e altera o status do anúncio para Em Negociação.
RN 3
Título
restrição de visualização das mensagens
Descrição
O conteúdo das mensagens do chat é restrito exclusivamente ao comprador e ao vendedor envolvidos na negociação.
Consultas
consultar as conversas ativas do usuário (como comprador ou vendedor), exibindo o status da última proposta e mensagens não lidas
Funcionalidade 17 compra (Marina)
Título
Processamento do pedido, checkout de pagamento e confirmação de entrega
Descrição
Módulo para a finalização da transação após o aceite da proposta no chat. O comprador escolhe a forma de pagamento (Simulação de Cartão, PIX ou Saldo da Carteira), informa o endereço de entrega e gera o pedido. O vendedor confirma o envio (com código de rastreio) e o comprador confirma o recebimento para liberar o valor ao vendedor.
Entidades envolvidas
AnuncioMarketplace, PedidoMarketplace, TransacaoPagamento, EnderecoEntrega, Usuário
RN 1
Título
retenção do valor em custódia (escrow)
Descrição
O valor pago pelo comprador fica retido no sistema com status Em Custódia e só é transferido para a conta do vendedor após o comprador confirmar o recebimento do produto no sistema ou após o prazo limite de tolerância (ex: 7 dias pós-entrega).
RN 2
Título
obrigatoriedade do código de rastreamento
Descrição
Após a confirmação do pagamento, o vendedor tem até 3 dias úteis para registrar o código de rastreio ou método de entrega no pedido. Se o prazo expirar, o pedido é cancelado automaticamente e o comprador reembolsado.
RN 3
Título
atualização dos dados do produto e journal
Descrição
Após a conclusão do pedido, o anúncio passa para o status Vendido, o estoque é atualizado e o sistema dispara um evento para a Funcionalidade 16 registrar a compra no journal do comprador.
Consultas
consultar os pedidos do usuário (compras e vendas) detalhando o status atual da entrega e do pagamento
Funcionalidade 18 (Davi)
Título
Sistema de reputação e avaliações de vendedores e compradores no Marketplace
Descrição
Permite que comprador e vendedor avaliem a experiência da transação após a conclusão de um pedido. A avaliação inclui nota (1 a 5 estrelas), tags de comportamento (ex: "Envio rápido", "Produto como descrito", "Bom comunicador") e um comentário textual. O sistema calcula a reputação geral do usuário no marketplace.
Entidades envolvidas
PedidoMarketplace, AvaliacaoMarketplace, ReputacaoUsuario, Usuário
RN 1
Título
vínculo exclusivo com pedido concluído
Descrição
Uma avaliação no marketplace só pode ser criada se existir um pedido com status Concluído associado aos dois usuários envolvidos.
RN 2
Título
avaliação única e prazo limite
Descrição
Cada parte (comprador e vendedor) pode enviar apenas 1 avaliação por pedido. O prazo limite para avaliar é de até 15 dias após a confirmação de entrega do produto.
RN 3
Título
recalculo da nota de reputação do usuário
Descrição
A inserção de uma nova avaliação atualiza imediatamente a média geral da reputação do usuário avaliado no banco relacional e incrementa o total de negociações bem-sucedidas no seu perfil público de vendedor.
Consultas
consultar o histórico de avaliações recebidas por um vendedor no marketplace com a nota média de reputação

### Claude · 17/11 22:35

Then your features are only two. Mapping the group's numbering to the official file: your **16 = F-19 (chat)** and **17 = F-20 (checkout)**. Both are already complete (25/25 and 26/26 scenarios). Before I write the feedback for the group, I'll check a few gaps per person so it's accurate.
`[ferramenta: Bash — Verify gaps in F-08, F-01, F-17 code]`  `[ferramenta: Bash — List scenario titles of pending features]`  `[ferramenta: Bash — Check bio limit and DesativarJogo logic]`  `[ferramenta: Edit — diagnostico.md]`  `[ferramenta: Edit — diagnostico.md]`

### Claude · 17/11 22:36

Entendido: daqui em diante só mexo nas suas funcionalidades, a F-19 (chat) e a F-20 (checkout). As dos outros ficam como feedback.

Na conferência apareceram mais dois problemas que entram no feedback:
- **F-01 (Caio):** o sistema sempre faz exclusão lógica do jogo, mesmo quando ele não tem nada vinculado. A RN 3 pede exclusão definitiva nesse caso.
- **F-08 (Bruno):** o limite da biografia no código é **160** caracteres, mas a RN pede **500**.

Também acrescentei ao [docs/diagnostico.md](docs/diagnostico.md) a tabela com os responsáveis e a conversão entre a numeração do grupo e a oficial.

Escrito para: os colegas do grupo, para colar no chat de vocês.

---

**📋 Diagnóstico do Game Tracker: o que falta para a entrega**

Rodei o build completo. O backend compila e todos os testes passam, mas **54 cenários BDD ainda estão pulados por `@pendente`**. Pela numeração do grupo, a situação de cada um é:

✅ **Completas (só revisar):**
- Lavínia: 2 (reviews), 3 (listas), 7 (similaridade)
- Bruno: 8 (zerado)
- Henrique: 10 (fórum)
- Davi: 13 (timeline), 14 (estatísticas), 18 (reputação)
- Caio: 15 (anúncios)
- Marina: 16 (chat), 17 (checkout)

🔴 **Caio**
- **1 (catálogo):** a RN 3 está incompleta. Hoje a remoção é sempre lógica, mas sem vínculos (reviews, journal, listas) deveria ser definitiva. Faltam os 2 cenários `@pendente` do `f01_catalogo_jogos.feature`, a tela de perfil da desenvolvedora e a proteção por papel nas rotas `catalogo/novo` e `catalogo/:id/editar`. O `JogoJpa` usa `@ManyToOne`/`@ManyToMany` para Desenvolvedora e Gênero, que são outros agregados. Deveria guardar só o Id.
- **4 (wishlist):** não tem nada implementado (domínio, API, tela, steps). São 6 cenários. A estatística de "presença em wishlists" da 14 depende dela.
- **5 (currently playing):** o código existe, mas o `.feature` está `@pendente` e não há steps. Ajustes:
  - a RN 3 pede data **e hora** (hoje salva só a data);
  - a mensagem de recusa difere da do `.feature`;
  - falta a consulta do perfil público de outro usuário.

🔴 **Bruno**
- **6 (favoritos/perfil):** faltam os favoritos (slots 1 a 4, reordenação, jogo sem repetir). A bio está limitada a 160 caracteres, mas a RN pede 500. Falta validar a extensão da capa (.png/.jpg/.webp) e o perfil público. São 9 cenários `@pendente`.
- **12 (journal manual):** o domínio já tem `criarManual`/`editar`, mas faltam caso de uso, endpoints, tela, tags, anexos (máximo de 3 imagens), mascaramento de spoiler e filtros. São 9 cenários `@pendente`.

🔴 **Henrique**
- **9 (lançamentos):** não tem nada implementado. São 9 cenários.
- **11 (moderação):** não tem nada implementado (denúncia, central, log imutável, advertência, exclusão lógica). São 9 cenários.
- **10 (fórum):** a regra de 5 MB e a validação do tipo de imagem estão no `ImagensDoForumController`. Deveriam ir para o domínio ou para a aplicação.
- Não aparece nenhum commit com o seu nome no histórico. Confere o `git config user.name/email`, porque o professor identifica a autoria pelos commits.

🟡 **Padrões de projeto (mínimo de 4, meta de 1 por pessoa)**
Hoje só existem 2 padrões distintos no código: Strategy (Lavínia na 7, Marina na 17) e Observer (Davi na 13/14). Sugestão para completar os 6:
- **Caio:** Proxy (cache e limite de chamadas na importação da Steam) e/ou Template Method (fluxo de cadastro de jogo). Os dois **já estão descritos no CML**, só falta o código.
- **Henrique:** Template Method no fluxo de ação moderativa (validar papel → exigir justificativa → aplicar → gravar log).
- **Bruno:** Iterator nos filtros ou na paginação do journal.
- **Marina:** Decorator no checkout (substitui o Strategy, que fica com a Lavínia).

🟡 **Geral**
- O `.env.backup`, com a chave JWT e a senha de admin, está commitado. Vou remover, mas os segredos precisam ser trocados.
- Ninguém fez ainda a declaração de uso de IA, que é obrigatória. Cada um vai precisar anexar as próprias conversas.
- O protótipo precisa do link **público** do Figma Make (`*.figma.site`). Hoje está o link de edição.
- No `pom.xml`, Davi, Henrique e Caio estão com o e-mail `email@exemplo.com`.

---

## O que posso fazer por você agora

Nas suas funcionalidades, posso:
- tirar o Spring da camada de aplicação de `negociacao` e `pedidos` (`@Configuration` + Decorator transacional), com a regra do ArchUnit limitada a esses pacotes;
- adicionar um Decorator real no checkout;
- conferir a F-19 e a F-20 contra as RNs.

Preciso saber se as tarefas que não são funcionalidade também estão liberadas para você:
- limpeza do repositório (`.env.backup`, `uploads/`);
- `docker-compose` completo;
- README;
- `docs/checklist-entrega.md`;
- estrutura de `entregaveis/ia/`.

Elas mexem em arquivos de todos, mas não no código de ninguém. Posso fazer?

### Marina · 17/11 22:39

todas as tarefas que nao sao funcionalidade eu posso mexer, pode sim

### Claude · 17/11 22:39

Starting with Phase 1 (repo hygiene) on a new branch `chore/elevar-entrega`.
`[ferramenta: Bash — Create branch and read backend config files]`  `[ferramenta: Bash — Find configurable upload paths]`  `[ferramenta: Bash — Untrack .env.backup, update gitignore and env example]`  `[ferramenta: Bash — Commit, then untrack uploads keeping .gitkeep files]`  `[ferramenta: Bash — Commit uploads cleanup]`

### Claude · 17/11 22:40

Local images are kept on disk, only untracked. Now the full Docker stack.
`[ferramenta: Bash — Check Angular output path and Docker availability]`  `[ferramenta: Bash — Check frontend build output and ignore files]`

### Claude · 17/11 22:40

Writing the Dockerfiles, Nginx config and compose file.
`[ferramenta: Bash — Write Dockerfiles, nginx config and compose file]`

### Claude · 17/11 22:40

The safety check misread the heredocs; nothing there deletes anything. I'll create the files with the Write tool instead.
`[ferramenta: Write — Dockerfile]`  `[ferramenta: Write — .dockerignore]`  `[ferramenta: Write — Dockerfile]`  `[ferramenta: Write — .dockerignore]`  `[ferramenta: Write — nginx.conf]`  `[ferramenta: Write — docker-compose.yml]`  `[ferramenta: Bash — Check JWT secret handling and validate compose]`

### Claude · 17/11 22:41

The backend already fails with a clear message when the key is missing. So I'll relax the compose check to keep `docker compose up -d postgres` working without a `.env`.
`[ferramenta: Edit — docker-compose.yml]`  `[ferramenta: Bash — Validate compose and start Docker Desktop]`

### Claude · 17/11 22:41

Docker Desktop is starting. I'll run the full stack test in the background with a throwaway key passed inline, so no `.env` gets created in the repo.
`[ferramenta: Bash — Build and start full Docker stack, smoke test]`

### Claude · 17/11 22:41

While that builds, I'll start Phase 2 on your contexts. First, how Spring is used in `negociacao` and `pedidos`.
`[ferramenta: Bash — Survey Spring usage in negociacao and pedidos]`  `[ferramenta: Bash — Find listeners and external users of these classes]`

### Claude · 17/11 22:41

No unit test builds these classes with `new`, so changing constructors is safe. Reading the `negociacao` files now.
`[ferramenta: Bash — Read negociacao application classes]`  `[ferramenta: Bash — Read pedidos application classes]`  `[ferramenta: Bash — Inspect total calculation, shipping and BDD injections]`

### Claude · 17/11 22:42

Your BDD steps only inject public use cases, so I can encapsulate the internal classes freely. Let me read the full F-19/F-20 RNs to find a genuine Decorator instead of forcing one.
`[ferramenta: Bash — List RN headers in F-19 and F-20 features]`  `[ferramenta: Bash — Read conversation access helper and repository port]`

### Claude · 17/11 22:43

I have what I need. Writing the ports first: `PublicadorDeEventos` in the domain shared kernel, plus `ExecutorDeTransacao` and the Template Method `RotinaDePrazo` in the application layer.
`[ferramenta: Bash — Check shared packages and event types]`  `[ferramenta: Bash — Read Docker smoke test output]`  `[ferramenta: Bash — Stop test stack and commit Docker setup]`

### Claude · 17/11 22:44

Phase 1 is done. Now the Phase 2 ports for your contexts.
`[ferramenta: Write — PublicadorDeEventos.java]`  `[ferramenta: Write — ExecutorDeTransacao.java]`  `[ferramenta: Write — RotinaDePrazo.java]`

### Claude · 17/11 22:44

I'll use SLF4J instead of `java.util.logging`, to match the project's existing log (it isn't Spring, so the rule still holds).
`[ferramenta: Bash — Switch template logging to SLF4J]`

### Claude · 17/11 22:44

Now the `negociacao` classes, starting with the protection Proxy (RN 3) and the access helper that relies on it.
`[ferramenta: Write — ConversasDoParticipante.java]`  `[ferramenta: Bash — Check exigirParticipante and helper usages]`  `[ferramenta: Write — AcessoAConversa.java]`  `[ferramenta: Write — AnunciosParaNegociacao.java]`

### Claude · 17/11 22:45

Now the remaining `negociacao` use cases. I need their original imports to rewrite them faithfully.
`[ferramenta: Bash — List imports of remaining use case files]`  `[ferramenta: Bash — Run migration script and review GerenciarPropostas diff]`

### Claude · 17/11 22:45

The script output reads correctly. Now some cleanup: the assignment order in the constructors, the duplicated blank line, and the third argument of `doParticipante` (the proxy makes it unnecessary).
`[ferramenta: Bash — Tidy constructors, blank lines and helper calls]`  `[ferramenta: Bash — Wrap two long lines in GerenciarPropostas]`

### Claude · 17/11 22:45

Now the manual ones: `ReservasDaNegociacao` (MANDATORY) and the two routines built on the Template Method.
`[ferramenta: Write — ReservasDaNegociacao.java]`  `[ferramenta: Write — ExpirarReservasVencidas.java]`  `[ferramenta: Write — ProcessarPrazosDosPedidos.java]`

### Claude · 17/11 22:46

Now the infrastructure adapters for the two ports, plus the `@Configuration` classes for the two contexts.
`[ferramenta: Write — ExecutorDeTransacaoSpring.java]`  `[ferramenta: Write — PublicadorDeEventosSpring.java]`  `[ferramenta: Bash — Locate VerificadorDeAcesso and scheduled routines]`  `[ferramenta: Write — NegociacaoConfig.java]`  `[ferramenta: Bash — Build proxy inline instead of as a bean]`  `[ferramenta: Bash — Wrap long constructor calls in NegociacaoConfig]`

### Claude · 17/11 22:47

Now `PedidosConfig`.
`[ferramenta: Write — PedidosConfig.java]`  `[ferramenta: Bash — Compile backend after migration]`

### Claude · 17/11 22:47

Compiles cleanly. Now the scoped ArchUnit rule.
`[ferramenta: Bash — Read ArchUnit test header]`  `[ferramenta: Edit — ArquiteturaTest.java]`  `[ferramenta: Bash — Run full backend verify after Phase 2]`

### Claude · 17/11 22:48

All green: 306 tests, the new ArchUnit rule passes, and your 51 F-19/F-20 scenarios still pass (157 total). Now unit tests for the two new patterns.
`[ferramenta: Bash — Check Mockito usage and test fixtures]`  `[ferramenta: Bash — Read IdentidadeAutenticada and test helpers]`

### Claude · 17/11 22:48

Writing the two pattern tests with plain fakes (no Spring, no Mockito, like the rest of the domain tests).
`[ferramenta: Write — ConversasDoParticipanteTest.java]`  `[ferramenta: Write — RotinaDePrazoTest.java]`  `[ferramenta: Bash — Run the two new pattern tests]`  `[ferramenta: Bash — Check surefire results for new tests]`

### Claude · 17/11 22:49

All 9 new tests pass. The ERROR line in the log is the failure the test simulates on purpose. Committing Phase 2 now.
`[ferramenta: Bash — Commit Phase 2 in two commits]`

### Claude · 17/11 22:49

Phase 2 is committed. Next, the CML consistency check (a shared deliverable, so it's in scope). First I'll confirm which events statistics actually consume.
`[ferramenta: Bash — Check statistics observer events and CML negotiation block]`  `[ferramenta: Bash — Read CML negotiation and orders sections]`  `[ferramenta: Bash — Read CML pattern header and payment strategy]`  `[ferramenta: Bash — Document implemented patterns in the CML]`

### Claude · 17/11 22:50

Let me check whether the Context Mapper extension is installed here, which would let me validate the CML.
`[ferramenta: Bash — Look for Context Mapper extension]`  `[ferramenta: Bash — Inspect Context Mapper extension contents]`

### Claude · 17/11 22:50

The extension ships the CML parser jars. I'll write a small standalone validator (in the scratchpad, outside the repo) that parses the file and lists syntax and validation errors.
`[ferramenta: Bash — Find Context Mapper DSL jar and standalone API]`  `[ferramenta: Bash — List standalone classes in DSL jar]`  `[ferramenta: Bash — Build and run standalone CML validator]`

### Claude · 17/11 22:50

The validator works. It reports 3 errors around lines 106–123 (`ContextoIdentidadeUsuario`), far from my edits. Let me confirm they already existed before this change.
`[ferramenta: Bash — Validate original CML and view failing block]`  `[ferramenta: Bash — Check how ID value objects are declared]`  `[ferramenta: Bash — Fix identity context CML errors and revalidate]`  `[ferramenta: Bash — View catalog CML lines with errors]`  `[ferramenta: Bash — Apply systematic CML fixes and revalidate]`

### Claude · 17/11 22:51

The CML now opens with **0 errors**. Let me check the 6 warnings and spot-check the diff.
`[ferramenta: Bash — Show remaining CML warnings and diff summary]`

### Claude · 17/11 22:51

Two real warnings remain: two contexts use IDs from upstream contexts with no relationship declared in the map. Let me see which contexts they are.
`[ferramenta: Bash — Identify contexts behind CML warnings]`

### Claude · 17/11 22:51

Both are relationships missing from the map: Estatísticas has one record per game (it uses `JogoId` from the catalog), and Notificação is addressed to a user. I'll add the two relationships.
`[ferramenta: Bash — Add missing context map relations and revalidate]`

### Claude · 17/11 22:51

The CML is now clean in Context Mapper's own validator: **0 errors and 0 warnings**, only 4 informational suggestions. Committing.
`[ferramenta: Bash — Commit CML fixes]`  `[ferramenta: Bash — Check error/loading/empty states in my screens]`  `[ferramenta: Bash — Inspect state handling in my marketplace screens]`  `[ferramenta: Bash — Check templates for loading and empty states]`

### Claude · 17/11 22:52

Your screens already handle error, loading and empty states. Phase 5 needs nothing in F-19/F-20. Moving on to Phase 6: restructuring `entregaveis/`. First, what references the files I'll move:
`[ferramenta: Bash — Find references to deliverable paths]`  `[ferramenta: Bash — Move stories and prototype files]`  `[ferramenta: Write — prototipo.md]`

### Claude · 17/11 22:52

Now the AI section, with a structure plus `TODO(grupo)`. The only filled-in content is what I can actually confirm: this session.
`[ferramenta: Write — declaracao_uso_ia.md]`  `[ferramenta: Write — README.md]`  `[ferramenta: Write — README.md]`  `[ferramenta: Bash — Read domain description and glossary]`

### Claude · 17/11 22:53

The glossary is thorough. To compare it with the code in both directions, I'll check the enum values in your contexts and a few names in other contexts.
`[ferramenta: Bash — List enum values in marketplace and other domain]`  `[ferramenta: Bash — Check F-20 RN 7 wording in feature and CML]`  `[ferramenta: Bash — Update glossary with marketplace terms and aliases]`

### Claude · 17/11 22:53

Let me check the `EnderecoEntrega` fields so the glossary row is accurate.
`[ferramenta: Bash — Read delivery address fields]`  `[ferramenta: Bash — Correct delivery address glossary row]`

### Claude · 17/11 22:54

The domain description PDF is now out of date compared with the `.md`. I'll check whether I can regenerate it here, then write `docs/pendencias.md`.
`[ferramenta: Bash — Check tools available to render PDF]`

### Claude · 17/11 22:54

Chrome is installed, so I can render the `.md` to HTML and print it to PDF in headless mode.
`[ferramenta: Bash — Render domain description markdown to PDF]`

### Claude · 17/11 22:54

The PDF regeneration was blocked by the permission system. I'll leave it as a manual step for you and carry on. Next, `docs/pendencias.md`.
`[ferramenta: Write — pendencias.md]`  `[ferramenta: Bash — Verify Steam/IGDB claim and read README top]`

### Claude · 17/11 22:54

Now the README. I'll move the per-feature endpoint detail (lines 17–456) into `docs/api.md` unchanged, then rewrite the README in the PetCollar style.
`[ferramenta: Bash — Move per-feature API sections to docs/api.md]`

### Claude · 17/11 22:54

Checking relative links in the moved content (they now live one folder deeper):
`[ferramenta: Bash — Find relative links in moved API doc]`  `[ferramenta: Bash — Fix links and find stale tech refs in API doc]`  `[ferramenta: Bash — Read F-16 event publishing section]`  `[ferramenta: Edit — api.md]`  `[ferramenta: Bash — Read my F-19/F-20 API sections]`

### Claude · 17/11 22:54

Adding the two patterns to your sections in `docs/api.md`:
`[ferramenta: Edit — api.md]`  `[ferramenta: Edit — api.md]`

### Claude · 17/11 22:55

Before writing the README, I'll confirm which seed data and test accounts exist in each profile.
`[ferramenta: Bash — Check seed classes and their profiles]`

### Claude · 17/11 22:55

Writing the new README.
`[ferramenta: Write — README.md]`

### Claude · 17/11 22:56

I'll check the README claims against the repo: the Cucumber report path, the classes it cites, and that the links resolve.
`[ferramenta: Bash — Verify README facts and local links]`  `[ferramenta: Bash — Update CONTRIBUTING and aplicacao package-info]`

### Claude · 17/11 22:56

Now `docs/checklist-entrega.md`.
`[ferramenta: Write — checklist-entrega.md]`

### Claude · 17/11 22:56

Correcting two points in the diagnosis that turned out wrong or out of date: the Pedidos → Estatísticas relation, and the CML validation that I *was* able to run in the end.
`[ferramenta: Bash — Correct stale findings in diagnostic doc]`

### Claude · 17/11 22:57

Now the record of this session as the example in `entregaveis/ia/interacoes/`. It's a summary, so it points Marina to attach the full export.
`[ferramenta: Write — marina-claude-code-2026-11-17.md]`

### Claude · 17/11 22:57

Final verification of all three builds before committing Phase 6.
`[ferramenta: Bash — Run backend verify, frontend tests and build]`

### Claude · 17/11 22:58

Everything is green: backend 315 tests (305 before + 10 new), BDD 157/157 run with 0 failures; frontend 10/10 tests and the build passes. Committing Phase 6 in logical commits.
`[ferramenta: Bash — Commit Phase 6 deliverables and docs]`  `[ferramenta: Bash — Verify moves committed and no coauthor lines]`

### Claude · 17/11 22:58

Terminei tudo o que estava ao seu alcance. Ficaram 10 commits na branch `chore/elevar-entrega`, que **não dei push**, e o build está verde do começo ao fim.

| Build | Antes | Agora |
|---|---|---|
| `./mvnw verify` | 305 testes, 0 falhas | **315 testes, 0 falhas** (10 novos) |
| Cenários Cucumber | 157 de 211 rodando | 157 de 211, todos passando (os 54 pulados são de funcionalidades dos colegas) |
| `npm test` / `npm run build` | verdes | verdes |
| `docker compose up --build` | só Postgres | banco + API + frontend, testado no navegador e com login pelo Nginx |

## O que mudou por fase

- **Fase 1, repositório:**
  - Tirei o `.env.backup` do Git. O arquivo continua na sua máquina.
  - `.env*` agora é ignorado e o `.env.example` está documentado.
  - Os uploads de teste saíram do Git.
  - O Docker foi refeito: Dockerfiles multi-stage, Nginx com proxy de `/api` e healthcheck no Postgres.
- **Fase 2, arquitetura (só F-19 e F-20):**
  - A aplicação da negociação e dos pedidos não depende mais do Spring. A transação e os eventos passam pelas portas `ExecutorDeTransacao` e `PublicadorDeEventos`, e os beans ficam em `NegociacaoConfig` e `PedidosConfig`.
  - O ArchUnit ganhou uma regra que garante isso nesses dois pacotes.
- **Fase 4, padrões:** fiz **Proxy** e **Template Method** em vez do Decorator que eu tinha prometido para você. O Decorator teria sido forçado; esses dois resolvem RNs reais:
  - `ConversasDoParticipante` aplica a F-19 RN 3.
  - `RotinaDePrazo` reúne as três rotinas de prazo.
  - Com isso o projeto chega aos **4 padrões mínimos** só com o seu código.
- **CML:** o arquivo **não abria no Context Mapper**. Validei com o parser da extensão: havia 14 erros, agora são 0. Também completei o Context Map e marquei quais padrões estão em código e quais só estão previstos.
- **Fase 6, entregáveis:**
  - Reorganizei a pasta `entregaveis/`, com as novas pastas `historias/`, `ia/` e `apresentacao/`.
  - Alinhei o glossário ao código do marketplace.
  - O README foi reescrito no estilo do PetCollar, e os endpoints foram para [docs/api.md](docs/api.md).
  - Criei [docs/checklist-entrega.md](docs/checklist-entrega.md) e [docs/pendencias.md](docs/pendencias.md).

## Ficou como TODO(grupo)

- Repositório público ou com acesso para @profsauloaraujo.
- Link público do Figma Make.
- Declaração de IA: cada um anexa as próprias interações. Para esta sessão, rode `/export` e salve em `entregaveis/ia/interacoes/`.
- Regerar o PDF da descrição do domínio. Tentei fazer pelo Chrome e o sistema de permissões bloqueou.
- Slides da apresentação.
- Decorator e Iterator para chegar a 6 padrões.

## Riscos

- **Segredos vazados:** a chave JWT e a senha de admin continuam no histórico do Git. **Precisam ser trocadas** onde foram usadas.
- **Mudança de comportamento na F-19:** a expiração de reservas agora trata cada conversa na própria transação. Antes era tudo numa só, e uma falha desfazia as outras. Os cenários continuam passando.
- **Divergência de regra na F-20 RN 7:** a história diz "7 dias pós-entrega", mas o `.feature`, o CML e o código contam a partir do envio. Alinhei o glossário ao código e registrei como P1 em `docs/pendencias.md`. Vale confirmar com o grupo.
- **Chance de não chegar a 6 padrões:** o mínimo de 4 está garantido, mas os outros 2 dependem dos colegas.

**Correções no feedback que mandei para o grupo:**
- Você ficou com Proxy e Template Method, não com Decorator.
- O CML já prevê Decorator na F-15/F-14 (Bruno/Henrique) e Iterator na F-13/F-16 (Henrique/Davi). Sugira esses dois no grupo.
- No diagnóstico eu tinha apontado a relação Pedidos → Estatísticas como inexistente. Ela existe; já corrigi o arquivo.

Quer que eu faça o push e abra o PR para a `main`?

### Marina · 17/11 23:02

[e-mail do integrante], [e-mail do integrante], [e-mail do integrante] pra colocar no pom.xml nos falta, a divergencia nao tem como ser alinhada entre o cml e a implementacao?
`[ferramenta: Bash — Locate tolerance wording and pom emails]`  `[ferramenta: Bash — Fill pom emails and align F-20 story text]`  `[ferramenta: Bash — Commit pom emails and story alignment]`

### Claude · 17/11 23:03

Fiz as duas coisas, cada uma em um commit na branch `chore/elevar-entrega`.

**E-mails no `pom.xml`:** associei cada e-mail pelas iniciais. Confira se está certo:
- Davi Marques → `[e-mail do integrante]`
- Henrique Brito → `[e-mail do integrante]`
- Caio Ferreira → `[e-mail do integrante]`

Também tirei esse item do [checklist](docs/checklist-entrega.md).

**A divergência da F-20 (RN 7):** o CML e a implementação já estavam alinhados, os dois contando os 7 dias a partir do **envio**. Quem destoava era a **história**, no `historias_game_tracker.txt`, que dizia "7 dias pós-entrega". Corrigi o texto da história para "7 dias contados do envio (registro do código de rastreio)", porque a plataforma não tem como saber a data real de entrega. Agora história, glossário, CML, `.feature` e código dizem a mesma coisa, e marquei a P1 como resolvida no [docs/pendencias.md](docs/pendencias.md).

Se você estava pensando em outra divergência entre o CML e o código, sobram duas, e as duas são da F-01 do Caio:
- **P5:** o CML e o glossário falam em importar do IGDB ou RAWG, mas o código importa da Steam.
- O CML descreve um Template Method e um Proxy para a F-01 que não existem no código. Marquei os dois como "[previsto]" no cabeçalho do CML.

Acertar isso é decisão do Caio: ou ele implementa os padrões, ou o CML passa a citar a Steam e os padrões saem do modelo. Posso ajustar o CML se ele preferir a segunda opção.

Ainda não dei push. Quer que eu suba a branch e abra o PR?

### Marina · 17/11 23:04

pode, lembre de nao colcoar coautoria em nada

### Claude · 17/11 23:04

Pushing and opening the PR, with no co-authorship or attribution line anywhere. First I'll extend the memory rule to cover PRs as well.
`[ferramenta: Read — sem-coautoria-claude.md]`  `[ferramenta: Write — sem-coautoria-claude.md]`  `[ferramenta: Bash — Verify no attribution, then push branch]`  `[ferramenta: Bash — Update memory index and open the pull request]`

### Claude · 17/11 23:05

Abri o PR: **https://github.com/marinaghoffmann/ProjetoRequisitos/pull/24**

Não tem coautoria em nada: nenhum dos 12 commits tem `Co-Authored-By`, e a descrição do PR saiu sem rodapé de atribuição. Também atualizei a minha memória para que isso valha sempre, em commits, PRs e comentários, e não só nos commits como estava antes.

A descrição do PR já traz para o grupo o resumo das mudanças e os pontos de atenção (troca dos segredos, checklist, interações de IA). O `CONTRIBUTING.md` pede revisão de pelo menos um colega antes do merge.

### Marina · 18/11 08:47

pronto, olhe agpra o pr de henrique https://github.com/marinaghoffmann/ProjetoRequisitos/pull/25 veja se faz sentido, tem conflitos, mas eu posso resolver e mergear ne?
`[ferramenta: Bash — Fetch PR 25 metadata and PR 24 status]`

### Claude · 18/11 08:47

PR #24 is already merged. #25 is large: 98 files, +3.5k/−1k. I'll check out Henrique's branch in a separate worktree, without touching yours, to see the conflicts and run the build.
`[ferramenta: Bash — List files changed in Henrique's PR]`

### Claude · 18/11 08:47

He also touches Caio's catalog (`Jogo`, `DesativarJogo`, `ImportarJogo`), the README, `SegurancaConfig` and `.gitignore`. Now a trial merge with the current `main` in a separate worktree:
`[ferramenta: Bash — Trial-merge main into Henrique's branch]`  `[ferramenta: Bash — Show .gitignore conflict and Henrique's README changes]`  `[ferramenta: Bash — Resolve conflicts in worktree and run backend verify]`  `[ferramenta: Bash — Install, test and build frontend of merged PR]`  `[ferramenta: Bash — Review authors, deps and catalog changes]`  `[ferramenta: Bash — Read F-12 feature scenarios and domain aggregate]`  `[ferramenta: Bash — Check handoff docs, markdown safety, route guards]`

### Claude · 18/11 08:49

The `$B:` syntax got mangled by zsh, so I'll read straight from the worktree. The frontend also finished:
`[ferramenta: Bash — Read frontend result, markdown helper, routes, handoff]`

### Claude · 18/11 08:49

I've finished the review. I'll remove the temporary worktree I created for the test (it was in the scratchpad, outside your repo).
`[ferramenta: Bash — Remove temporary review worktree]`

### Claude · 18/11 08:49

Pode sim, e o PR faz sentido. Resolvi os conflitos numa cópia temporária, só para testar, e com a `main` atual tudo passa:
- **Backend:** 339 testes, 0 falhas. O BDD agora roda 183 dos 228 cenários: a F-12 saiu do `@pendente` e entram 3 funcionalidades a mais no total.
- **Frontend:** 12 testes passando e build ok.

**Os conflitos são só em documentação:**
- `.gitignore`: é só manter os dois blocos, o seu e as duas linhas dele dos `PLANO_F9/F10.md`.
- `README.md`: ele documentou a F-12 e a F-13 no README antigo. Na `main` esse detalhe agora fica em `docs/api.md`. A resolução é manter o README novo e levar o texto dele para `docs/api.md`, além de atualizar o status da F-12 no README e no `docs/checklist-entrega.md`.

Nenhum dos dois conflitos mexe no código dele, então resolver está dentro do que você pode fazer. O `CONTRIBUTING.md` pede a revisão de 1 colega, e a sua conta.

**O que está bom:**
- A F-12 está completa nas quatro camadas, com tela, notificações e os 9 cenários originais mais 14 extras.
- O contexto de Notificação, que só existia no CML, finalmente tem código.
- O Markdown do fórum é seguro: HTML desligado, imagens desligadas e sanitização do Angular.
- As rotas novas têm guarda de papel.

**Pontos para mandar para ele (nenhum bloqueia o merge):**
1. **Regra nova sem história.** A "data estimada" (`ESTIMADA`) nunca vira `LANCADO` sozinha, mas a RN 1 diz que, ao chegar a data, o status muda para "Lançado". Se o grupo aceitar, ele precisa registrar isso na história, no glossário e no CML. Senão vira divergência como a da F-20.
2. **Mexe no código do Caio.** `DesativarJogo`, `ImportarJogo` e `Jogo`, do catálogo, foram alterados. O `DesativarJogo` passou a chamar direto os repositórios de lançamentos, o que inverte o Context Map: o catálogo é *upstream* de lançamentos. Seria melhor publicar um evento, como ele mesmo já fez com `DataJogoAlterada`. E o Caio precisa saber dessas mudanças.
3. **Arquivos fora do lugar em `entregaveis/`.** `HANDOFF_F9.md` é uma nota de trabalho desatualizada: diz que as mudanças "ainda não [foram] commitadas". `PROPOSTA_COMUNIDADES_JOGOS.md` é uma proposta de funcionalidade nova. Nenhum dos dois é entregável. O ideal é mover para `docs/` ou apagar. Se foram gerados com IA, entram na declaração de IA dele.
4. **Identidade no Git.** Os commits dele saem como `Ricobrto <[e-mail do integrante]>`, não com o e-mail da CESAR. O professor identifica a autoria pelos commits, então vale ele conferir se esse e-mail está vinculado à conta do GitHub.

Se quiser, eu resolvo os conflitos na branch dele (`feat/HenriqueBrito`) como descrevi e dou push. Depois é só você mergear. Como é a branch de outra pessoa, prefiro sua confirmação antes do push.

### Marina · 18/11 08:50

pode
`[ferramenta: Bash — Check out Henrique's branch and start merge]`  `[ferramenta: Bash — List README hunks changed by Henrique]`

### Claude · 18/11 08:51

He only changed the F-12 and F-13 sections. Resolving: the README stays as on `main`, his text goes into `docs/api.md`, and the `.gitignore` keeps both blocks.
`[ferramenta: Bash — Resolve conflicts and port F-12/F-13 docs]`

### Claude · 18/11 08:51

Let me confirm the actual scenario counts for F-12 and F-13 so the matrix is right.
`[ferramenta: Bash — Count F-12 and F-13 scenarios]`

### Claude · 18/11 08:51

F-12 has 22 scenarios (not 23, as I had written) and F-13 went from 10 to 14. Fixing:
`[ferramenta: Bash — Fix scenario counts and stage resolution]`

### Claude · 18/11 08:51

Conflicts resolved. Now the full build of the merge before committing:
`[ferramenta: Bash — Run full backend and frontend builds on merge]`

### Claude · 18/11 08:52

All green. Committing the merge (no co-authorship) and pushing to Henrique's branch.
`[ferramenta: Bash — Commit merge and push to Henrique's branch]`

### Claude · 18/11 08:53

The merge commit was created, but the push failed on a network error (DNS couldn't resolve github.com). Retrying:
`[ferramenta: Bash — Retry push and check PR mergeability]`

### Claude · 18/11 08:54

The push went through (`0cbe9db..23c5333`). Only the GitHub API check failed. Trying again:
`[ferramenta: Bash — Check PR mergeability and return to main]`

### Claude · 18/11 08:56

Resolvi os conflitos e dei push na branch do Henrique (`feat/HenriqueBrito`, commit `23c5333`). O PR #25 deve estar pronto para você mergear: é só clicar em **Merge** no GitHub.

Não consegui confirmar o status de "mergeable" pela API do GitHub, que estava com falha de conexão daqui. Mas o merge com a `main` foi feito localmente e enviado, então o GitHub não deve acusar mais conflito.

**Como resolvi:**
- **`README.md`:** fica o formato novo. A F-12 aparece como ✅ e o contexto de Notificação agora tem pacote (`notificacao`).
- **`docs/api.md`:** recebeu o texto que ele escreveu para a F-12 (seção nova) e para a F-13 (substitui a antiga), sem alterações.
- **`.gitignore`:** ficaram as regras novas de uploads e `.env` e as linhas dele dos planos locais.
- **`docs/checklist-entrega.md`:** F-12 com 22/22 cenários e F-13 com 14/14. O BDD agora roda 183 de 228 cenários e só sobram 6 funcionalidades com `@pendente`.

**Testes no resultado do merge:** `./mvnw verify` com 339 testes e 0 falhas; `npm test` com 12 testes e `npm run build` passando.

O commit de merge saiu sem coautoria. Não mexi em nenhum código dele, só em documentação. Os 4 pontos da revisão continuam valendo para mandar para ele:
- data estimada sem história;
- acoplamento com o catálogo do Caio;
- arquivos de handoff e proposta dentro de `entregaveis/`;
- e-mail dos commits.

Sua cópia local voltou para a `main`.

### Marina · 18/11 08:57

eu tenho como ajustar essas coisas e commitar na branch dele

### Claude · 18/11 08:57

Tecnicamente dá: a branch está no seu repositório e o push que fiz agora funcionou. A questão é quais itens cabem a você pela regra que você mesma definiu. Também vale avisar o Henrique antes de commitar na branch dele, para ele não subir algo por cima e gerar conflito.

| Ponto | Você pode ajustar? | Por quê |
|---|---|---|
| 3. Handoff e proposta em `entregaveis/` | **Sim** | É organização dos entregáveis, não funcionalidade. É só mover para `docs/` ou apagar. |
| 1. Data estimada sem história | **Só a parte de documentação**, depois que ele decidir | Manter ou não a regra é decisão de negócio da F-12, então é dele. Se ele mantiver, você pode atualizar história, glossário e CML. |
| 2. `DesativarJogo` acoplado a lançamentos | **Não** | É código de funcionalidade, da F-12 dele e do catálogo do Caio. Trocar a chamada direta por um evento muda o comportamento dos dois, então fica com o Henrique, com o Caio sabendo. |
| 4. E-mail dos commits | **Não** | Só o Henrique resolve: ele precisa vincular o `[e-mail do integrante]` à conta dele no GitHub (Settings → Emails) ou passar a usar o e-mail da CESAR. Reescrever o autor dos commits que já estão no remoto exigiria force push, e não vale o risco. |

Se quiser, faço agora o item 3 na branch dele e deixo os itens 1 e 2 na mensagem para ele.

### Marina · 18/11 08:57

pode ajustar tudo

### Claude · 18/11 08:57

Authorization noted for all items. Item 4 is the only one I can't do from here (more on that at the end). Starting with his branch up to date:
`[ferramenta: Bash — Update branch and find catalog→lancamentos coupling]`  `[ferramenta: Bash — Inspect DesativarJogo, sync imports, related scenario]`  `[ferramenta: Bash — Check DesativarJogo direct instantiation]`  `[ferramenta: Write — JogoDesativado.java]`  `[ferramenta: Write — DesativarJogo.java]`  `[ferramenta: Bash — Add JogoDesativado listener in launch sync]`

### Claude · 18/11 08:58

To keep the coupling from coming back, I'll add an ArchUnit rule: the catalog cannot depend on the launches context (it's upstream in the Context Map).
`[ferramenta: Edit — ArquiteturaTest.java]`  `[ferramenta: Bash — Run backend verify after decoupling]`

### Claude · 18/11 08:59

Green: 340 tests, and the scenario "Desativar jogo cancela alertas do lançamento" still passes, now through the event. Committing item 2:
`[ferramenta: Bash — Commit decoupling change]`

### Claude · 18/11 08:59

Now item 3: moving the two working documents out of `entregaveis/` and into `docs/`. First, who references them:
`[ferramenta: Bash — Find references and read doc headers]`  `[ferramenta: Bash — Move working docs from entregaveis to docs]`

### Claude · 18/11 08:59

The `comunidades_jogos/` and `f12_lancamentos/` folders still exist on disk. Let me see what's in them before doing anything:
`[ferramenta: Bash — List leftover folders contents]`  `[ferramenta: Bash — Remove empty dirs and commit doc move]`  `[ferramenta: Bash — Read F-12 story, CML aggregate and glossary rows]`  `[ferramenta: Bash — Document estimated date rule and validate CML]`

### Claude · 18/11 09:00

The CML is still at 0 errors. I'll fix the order in the pendências table (P8 went in before P7) and commit:
`[ferramenta: Bash — Reorder pendencias and commit documentation]`  `[ferramenta: Bash — List all author identities in history]`  `[ferramenta: Write — .mailmap]`  `[ferramenta: Bash — Verify mailmap, commit and push to branch]`

### Claude · 18/11 09:00

Fiz os quatro ajustes e já dei push na branch do Henrique (`23c5333..1a78da9`), sem coautoria em nenhum commit. O build continua verde: 340 testes, 0 falhas, e o CML segue sem nenhum erro. O PR #25 está pronto para você mergear.

| Ponto | O que fiz | Commit |
|---|---|---|
| 1. Data estimada | Mantive a regra do Henrique e registrei na história, no glossário e no CML. A data **Confirmada** passa a ser a "data oficial" de que a RN 2 já falava; a **Estimada** é só uma previsão, sem alerta e sem virar "Lançado". Entrou como P8 em `docs/pendencias.md`. | `docs(f12): registra a data estimada…` |
| 2. Acoplamento com o catálogo | O `DesativarJogo` agora só publica o evento `JogoDesativado`, e a sincronização dos lançamentos cancela os alertas na mesma transação, como já acontecia com a mudança de data. Também acrescentei uma regra no ArchUnit para o catálogo nunca mais depender dos lançamentos. O cenário "Desativar jogo cancela alertas" continua passando. | `refactor(f01,f12): catálogo avisa a desativação do jogo por evento` |
| 3. Arquivos em `entregaveis/` | A nota de implementação e a proposta de comunidades foram para `docs/`. Corrigi a nota, que ainda dizia "não commitado". | `docs(f12,f13): tira as notas de trabalho…` |
| 4. E-mail dos commits | Criei um `.mailmap` que junta as identidades de cada um. No `git shortlog`, os 7 commits do Henrique aparecem como `Henrique Brito <[e-mail do integrante]>`, e os dois "Caio" e as duas "Lavínia" também se unem. Nenhum commit foi reescrito. | `chore: une as identidades de Git…` |

**O que só eles resolvem:**
- **Henrique:** para os commits contarem no perfil dele no GitHub, ele precisa adicionar o e-mail `[e-mail do integrante]` à própria conta (Settings → Emails). O `.mailmap` não resolve isso no site, só no histórico do Git.
- **Caio:** avise que o `DesativarJogo`, que é código dele, mudou: agora publica um evento em vez de chamar os lançamentos.
- **Grupo:** a regra da data estimada é nova em relação às histórias, então vale todo mundo saber dela ao revisar o PR.

Sua cópia local voltou para a `main`.

### Marina · 18/11 09:05

pronto, veja agora esse pr https://github.com/marinaghoffmann/ProjetoRequisitos/pull/26/commits
`[ferramenta: Bash — Fetch PR 26 metadata]`

### Claude · 18/11 09:06

Bruno's PR (F-08, "6" in the group's numbering): one commit, 30 files, no conflicts. I'll look at the files and test the merge with `main` in a separate worktree.
`[ferramenta: Bash — List PR 26 files and base status]`  `[ferramenta: Bash — Retry fetch and list PR 26 files]`

### Claude · 18/11 09:08

The network to GitHub is unstable (the `fetch` is taking a while). I'll wait for this attempt to finish.
`[ferramenta: ToolSearch — select:Monitor]`

### Claude · 18/11 09:08

I'm waiting on the `fetch` of Bruno's branch: the connection to GitHub is unstable and the first attempt failed with DNS. As soon as the download finishes, I'll test the merge with `main`, run the builds and check the F-08 rules (500-character bio, slots 1–4, cover extension, scenarios out of `@pendente`).
`[ferramenta: Bash — Read fetch/diff output for PR 26]`

### Claude · 18/11 09:09

All the `fetch` attempts failed again. Let me check whether GitHub is reachable now, and fetch the PR ref directly:
`[ferramenta: Bash — Test GitHub connectivity and fetch PR branch]`  `[ferramenta: Bash — Fetch main and Bruno's branch]`

### Claude · 18/11 09:09

The fetch worked. Now the diff and the base:
`[ferramenta: Bash — Show PR 26 diff stat and base]`

### Claude · 18/11 09:09

Bruno's branch is based on an old `main` (from before PRs #24 and #25), but GitHub reports no conflicts. Let me look at the key parts: domain, feature, README and `angular.json`.
`[ferramenta: Bash — Show domain, feature and angular.json diffs]`  `[ferramenta: Bash — Show README, security and controller changes]`  `[ferramenta: Bash — Trial merge PR 26 into current main]`  `[ferramenta: Bash — Run backend and frontend builds on merged PR 26]`  `[ferramenta: Bash — Inspect favorites use case and JPA mapping]`  `[ferramenta: Bash — Remove temporary PR 26 worktree]`

### Claude · 18/11 09:11

O PR #26 do Bruno (F-08, a "6" do grupo) está bom e pode entrar. Só a documentação precisa de ajuste antes do merge.

Testei o merge dele com a `main` atual numa cópia separada:

| Verificação | Resultado |
|---|---|
| Conflitos | Nenhum |
| `./mvnw verify` | 349 testes, 0 falhas (eram 340), e o ArchUnit continua verde |
| Cenários Cucumber | 202 de 234 rodam e passam. A F-08 saiu do `@pendente` e ganhou 5 cenários a mais |
| `npm test` / `npm run build` | 12 testes passando, build ok |

**O que está bem feito:**
- As três RNs estão cobertas:
  - até 4 favoritos, com reordenação automática;
  - o mesmo jogo não ocupa dois slots;
  - bio de até **500 caracteres** e capa só em `.png`, `.jpg` ou `.webp`.
- Isso **resolve a pendência P2**: o limite da bio estava em 160.
- A capa recusa `javascript:` e URLs com usuário embutido, e há um cenário testando isso.
- Os favoritos guardam só o Id do jogo, sem relação JPA com outro agregado. A inclusão valida que o jogo existe e está ativo, e uma trava no banco impede que duas alterações simultâneas do mesmo perfil se atropelem.
- O perfil público pode ser aberto sem login e não expõe e-mail nem senha.

**O que precisa ajustar:**
1. **README no lugar errado.** A branch dele partiu da `main` antiga, de antes dos PRs #24 e #25. O Git junta sem acusar conflito, mas joga a seção "Favoritos e perfil público" no **topo do README novo**, antes de "Entregáveis". Ela deveria ir para `docs/api.md`. Também falta marcar a F-08 como ✅ no README e no checklist, e a P2 como resolvida.
2. **PR sem descrição.** É só uma observação: o PR foi aberto com a descrição vazia.

Os commits dele usam `[e-mail do integrante]`, e o `.mailmap` que entrou no #25 já junta essa identidade com o e-mail da CESAR.

Quer que eu faça o ajuste 1 na branch dele (`feat/f6-favoritos-perfil`), como fiz na do Henrique? Seria trazer a `main` atual, mover a seção para `docs/api.md`, atualizar README, checklist e pendências, rodar os testes e dar push. Aí é só você mergear.

### Marina · 18/11 09:14

pode fazer
`[ferramenta: Bash — Check out Bruno's branch and merge main]`  `[ferramenta: Bash — Move section to api.md and update statuses]`  `[ferramenta: Bash — Fix count and run full builds on merge]`

### Claude · 18/11 09:15

Everything is green and the README is back to starting at "Entregáveis". Committing the merge (no co-authorship) and pushing to Bruno's branch:
`[ferramenta: Bash — Commit merge and push to Bruno's branch]`

### Claude · 18/11 09:15

Push done. Your local `main` was 13 commits behind (the merges of #24 and #25), so I'll fast-forward it:
`[ferramenta: Bash — Fast-forward local main]`

### Claude · 18/11 09:16

Dei push na branch do Bruno (`feat/f6-favoritos-perfil`, `17d1a3e..786e047`) e o PR #26 está pronto para você mergear. O commit de merge saiu sem coautoria.

O que ajustei, só em documentação e sem mexer no código dele:
- **README:** tirei a seção "Favoritos e perfil público" do topo e marquei a F-08 como ✅, no pacote `biblioteca.perfil`.
- **`docs/api.md`:** a seção foi para cá como "Favoritos e perfil público (F-08)", logo antes da F-12.
- **`docs/checklist-entrega.md`:** F-08 com 13/13 cenários, BDD com 202 de 234 cenários rodando e só 5 funcionalidades ainda com `@pendente`: F-01, F-06, F-07, F-14 e F-15.
- **`docs/pendencias.md`:** P2 (bio de 500 caracteres) marcada como resolvida.

Rodei tudo depois do merge: `./mvnw verify` com 349 testes e 0 falhas; `npm test` com 12 testes e `npm run build` passando.

Também atualizei a sua `main` local, que estava 13 commits atrás do GitHub.
