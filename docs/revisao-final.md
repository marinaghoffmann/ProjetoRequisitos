# Revisão final da entrega: Game Tracker

Revisão feita em 06/12/2026 sobre a `main` (`837d1dd`), no papel do professor. Nada foi alterado no repositório
além deste arquivo. Cada item tem a evidência (arquivo:linha ou comando e saída). "Não verificado" quer dizer
que não foi possível conferir, e o motivo está ao lado.

Legenda: 🔴 bloqueante (pode tirar nota) · 🟡 importante (inconsistência visível ou risco na apresentação) ·
⚪ menor (polimento).

---

## Atualização de 06/12, à noite (branch `docs/revisao-final-ajustes`)

Feito depois da revisão, um commit por item:

| Achado | Situação | Commit |
|---|---|---|
| 🔴 2. Declaração de IA × Git | ✅ O registro e a declaração da Marina listam os commits em funcionalidades de colegas (F-01, F-06, F-07, F-12 a F-17 e o frontend), com o dono de cada uma | `21b8d58` |
| 🟡 1. Slides | ✅ Os slides não serão entregues: a linha saiu do README e o item saiu do checklist (a pasta já tinha sido removida em `775f1a7`) | `6f11b25` |
| 🟡 6. CML e glossário × código | ✅ O CML foi reescrito com os nomes das classes: 275 elementos, todos com classe correspondente, e os valores dos enums iguais. A identidade é `UUID`, e os casos de uso ficam no bloco `Application`. O Context Map foi refeito pelas dependências reais e inclui Customer/Supplier, Partnership e Shared Kernel. A validação com a biblioteca do Context Mapper 6.12 deu **0 erros e 0 avisos**. O glossário ganhou a coluna "No código", e o PDF foi regerado | `c9b1aae`, `45f0290` |

**Nova verificação da IA (🔴 1), depois dos PRs #43 e #44:**

| Integrante | Declaração (tabela 1) | Interações | Assinatura | Pendente |
|---|---|---|---|---|
| Marina | ✅ atualizada | resumo detalhado | ❌ | `TODO(Marina)`: exportar as conversas e confirmar como revisou o diff |
| Lavínia | ❌ `TODO` | ❌ nada | ❌ | tudo |
| Caio | ✅ | ✅ conversas de 02/12 e 05/12 exportadas (676 linhas); o Copilot foi declarado como não recuperável | ✅ | `caio-claude-2026-11-22.md:42` (como revisou de 24/11 a 05/12); o `interacoes/README.md:31` ainda diz "exportar a conversa completa" |
| Davi | ✅ | resumo | ✅ | `davi-claude-2026-10-a-11.md:9`: exportar a conversa |
| Henrique | ❌ `TODO` | ❌ nada | ❌ | tudo |
| Bruno | ✅ (OpenAI Codex) | resumo com os commits (todos conferidos: existem e são dele) | ✅ | `bruno-codex-2026-11-a-12.md:9`: anexar as conversas originais. **Usa a numeração interna com o prefixo "F-"** ("F-08 registros de conclusão", "F-06 favoritos", "F-12 journal"), que conflita com a oficial (F-11, F-08 e F-15; a F-12 oficial é Lançamentos, do Henrique). Isso aparece na tabela 1, na tabela 2 e no registro dele |

O 🔴 1 continua aberto: faltam Lavínia e Henrique por inteiro, as exportações da Marina, do Davi e do Bruno, e as
assinaturas da Marina, da Lavínia e do Henrique. O 🔴 3 (autoria dos padrões) não foi tratado nesta rodada.

## 1. Veredito geral

**Sim, com ressalvas.** O código é a parte mais forte da entrega: o `./mvnw clean verify` passa com 419 testes,
os 277 cenários Cucumber rodam sem falha nem cenário ignorado, o grep confirma a regra de dependência da arquitetura
limpa, e os seis padrões existem e estão em uso. As ressalvas estão fora do código. A **declaração de IA está
incompleta**: três integrantes não têm nenhuma interação e nenhuma conversa foi exportada. Além disso, ela
**contradiz o histórico do Git**. A regra "cada aluno usa um padrão" só se sustenta pelo README: no Git, o padrão
do Caio e dois dos três padrões do Henrique foram commitados pela Marina. Corrigir a declaração de IA é condição para
entregar. A autoria dos padrões precisa ao menos de uma resposta pronta para a apresentação.

## 2. Os 14 requisitos

| # | Requisito | Status | Evidência | O que falta |
|---|---|---|---|---|
| 1 | GitHub, público ou com acesso do professor | ✅ | `gh repo view` → `"visibility":"PUBLIC"`; `main` igual a `origin/main` | O `docs/checklist-entrega.md:10` ainda diz `TODO(grupo)`: atualizar |
| 2 | Java (Spring Boot, JPA, Angular) | ✅ | `backend/pom.xml` (Java 21, Spring Boot), `frontend/` (Angular), JPA em `infraestrutura/persistencia` | — |
| 3 | Descrição do domínio com linguagem onipresente | ✅ | `entregaveis/dominio/descricao_do_dominio.md` (glossário na linha 63) e o `.pdf`, ambos do commit `837d1dd` | Alinhar os nomes que divergem do código (achado 🟡 6) |
| 4 | Mapa de histórias | 🟡 | `entregaveis/mapa/*.png` e `.pdf`: 6 atividades, passos numerados com F-xx oficiais, histórias | Cita "IGDB/RAWG" (o código usa a Steam); todos os cartões estão como "NOT READY"; há uma única faixa, "Release MVP", sem outras releases |
| 5 | Protótipos de alta fidelidade | 🟡 | `https://pearl-spent-94260914.figma.site/` responde 200 sem login (`curl`); 27 capturas em `entregaveis/prototipo/telas/` | As capturas não cobrem F-08 (perfil), F-14 (moderação), F-01 (cadastro manual e desenvolvedora) nem F-21 (avaliar). Não verifiquei se o site publicado tem essas telas, porque é uma SPA e o `curl` só traz o shell |
| 6 | Modelo no Context Mapper | 🟡 | `entregaveis/cml/game_tracker.cml`: 9 subdomínios, 19 BCs, 30 agregados, Context Map com U/D, OHS/PL, ACL e CF | 9 agregados com nome diferente do código; sem Shared Kernel nem Customer/Supplier; padrões "[previsto]" que não existem no código. Validação da sintaxe **não verificada**: não há Context Mapper CLI nesta máquina |
| 7 | Cenários BDD | ✅ | 21 `.feature`, todos com `# language: pt`, sem `@pendente`, `@ignore` nem `@wip` (`grep -rn "@"` vazio) | Na F-19 e na F-20, a numeração das RNs é interna (achado 🟡 5) |
| 8 | Automação com Cucumber | ✅ | 277 casos executados, 0 FAILED/SKIPPED/UNDEFINED/PENDING (`target/cucumber-relatorio.html`); os steps injetam casos de uso reais, sem Mockito (`grep -l Mockito bdd/Passos*` vazio) | Atualizar o javadoc desatualizado do runner (⚪) |
| 9 | DDD nos 4 níveis | 🟡 | Preliminar, estratégico, tático e operacional estão presentes (seção 3 do README e o Passo 3 abaixo) | Ids são `UUID`, não VOs `XxxId` (achado 🟡 4) |
| 10 | Arquitetura limpa | ✅ | O grep confirma: o domínio só importa `java.*`, e a aplicação só `java.*` e `org.slf4j`; não há import de infra/apresentação para dentro nem de infra para apresentação. `ArquiteturaTest` com 7 regras | Pequenas brechas do ArchUnit e de controllers (⚪) |
| 11 | ≥ 4 padrões; os 6 aparecem; cada aluno tem um | 🟡 | Os 6 existem e estão em uso (seção 4) | A autoria no Git não bate com o responsável declarado (achado 🔴 3) |
| 12 | Persistência ORM | ✅ | 39 `@Entity` `XxxJpa` separadas do domínio, adapters `XxxRepositorioPostgres`; cascata da review (`ReviewJpa.java:57`), log `@Immutable` (`LogModeracaoJpa.java:21`) | Subida no PostgreSQL **não verificada** (sem Docker) |
| 13 | Apresentação web | 🟡 | Angular compila, 32 testes Vitest passam e há rota para todas as funcionalidades | Telas **não testadas no navegador**: não havia ferramenta de navegador nesta sessão nem Docker. Há rotas de edição sem guard (⚪) |
| 14 | Declaração de IA e interações | ❌ | `entregaveis/ia/declaracao_uso_ia.md` com 20+ `TODO`; `interacoes/` só tem Marina, Caio e Davi, e em forma de resumo | Achados 🔴 1 e 🔴 2 |

## 3. Achados

### 🔴 Bloqueantes

**🔴 1. Declaração de IA incompleta e sem as interações reais.**
- **Evidência:** `entregaveis/ia/declaracao_uso_ia.md:8,16,20,21,29-31,34-36,49,55-60` (`TODO(grupo)`, `TODO(Bruno)`,
  `TODO(Caio)`); `entregaveis/ia/interacoes/README.md:29-34`. Lavínia, Henrique e Bruno não têm arquivo nem
  declaração de não uso. Os arquivos da Marina e do Caio dizem "Conversa completa: `TODO`: exportar". As assinaturas
  da seção 4 estão pendentes para 5 dos 6.
- **Impacto:** o requisito 14 pede as interações ou a declaração de não uso. Do jeito que está, o requisito não é
  cumprido para metade do grupo.
- **Correção:** cada integrante exporta as conversas (ou declara por escrito que não usou IA) em
  `entregaveis/ia/interacoes/`, completa a sua linha nas tabelas 1 a 4 e assina. Depois, remover todos os `TODO`.
- **Responsável:** cada um a sua linha (Lavínia, Henrique e Bruno sem nada; Caio e Marina sem a exportação).

**🔴 2. A declaração de IA contradiz o histórico do Git.**
- **Evidência:** `entregaveis/ia/interacoes/marina-claude-code-2026-11-17.md` diz que a IA só recebeu código das
  "funcionalidades dela (F-19 e F-20)" e que, nas dos colegas, "só levantaria o que falta". Pelo `git blame`, Marina
  é autora de 1022 das 1090 linhas de `moderacao` (F-14, Henrique) e de 843 das 1484 de `catalogo` (F-01, Caio). Pelo
  `git log -S "class X"`, ela introduziu `CapturasEmCache` (F-01), `IteradorDeRespostas` (F-13),
  `ConteudoRemovidoDecorator` (F-14) e `OuvintesDeEventosSpring` (F-16/F-17). Há 4 commits com coautoria
  `Claude Opus` da Marina, 17 do Davi e 2 do Caio (Copilot e Claude Haiku). A tabela 2 da declaração não cita F-01,
  F-13 nem F-14.
- **Impacto:** o professor que cruzar a declaração com o `git log` vai ver uma afirmação falsa. Esse é o tipo de
  inconsistência que pesa mais do que a falta de um item.
- **Correção:** reescrever o registro da Marina e a tabela 2 de `declaracao_uso_ia.md` com o escopo real (incluir as
  sessões posteriores a 17/11 e as funcionalidades de colegas tocadas com IA).
- **Responsável:** Marina, com o grupo.

**🔴 3. A regra "cada aluno usa um padrão" não se sustenta pela autoria no Git.**
- **Evidência:** `git log -S "class CapturasEmCache"` → `1438192 Marina Hoffmann` (o único padrão atribuído ao Caio,
  README, seção "Padrões de projeto"); `IteradorDeRespostas` → `9d29626 Marina`; `ConteudoRemovidoDecorator` →
  `23b77de Marina`. O único padrão escrito pelo Henrique, `FluxoAcaoModerativa` (`bb4230c`), tem **uma** subclasse
  concreta (`GerenciarModeracao.java:125`, a `AcaoSobreConteudo` privada), e as ações variam por um `switch` dentro de
  `aplicar()` (`GerenciarModeracao.java:170`), não por subclasses.
- **Impacto:** se o professor perguntar ao Caio "explique o seu padrão" ou abrir o `git log`, o Caio fica sem padrão
  próprio. O Template Method do Henrique pode ser contestado como fraco.
- **Correção (código):** (a) o Caio assume e evolui um padrão na F-01, F-06, F-07 ou F-18 com commits dele (por
  exemplo, o `CadastroJogoTemplate` "[previsto]" no CML, `game_tracker.cml:37`, com as duas origens API e Manual);
  (b) transformar as ações do `FluxoAcaoModerativa` em subclasses (ocultar, remover, editar, mover, encerrar), com
  commits do Henrique. **(Apresentação):** no mínimo, cada um precisa saber explicar o padrão que leva o seu nome.
- **Responsável:** Caio e Henrique.

### 🟡 Importantes

**🟡 1. Slides inexistentes, e o README aponta para eles.** `README.md` ("Slides da apresentação") →
`entregaveis/apresentacao/`, que não existe (o único link quebrado do README). **Correção:** versionar os slides ou
tirar a linha. **Responsável:** grupo.

**🟡 2. Segredos no histórico.** O commit `6f8d683` removeu `.env.backup` com
`APP_SECURITY_JWT_SECRET=Z2Yy730P…` e `APP_BOOTSTRAP_ADMIN_PASSWORD=admin12345`; a branch não mesclada
`origin/improvements` (`147fb87`, Caio) põe `admin@admin.local / admin12345` no `.env.example`. O código atual está
limpo (`application.properties` lê tudo do ambiente; o perfil `h2` tem uma chave só de desenvolvimento, documentada).
O `docs/checklist-entrega.md:75` orienta a trocar os valores. **Impacto:** baixo (não há deploy), mas é visível.
**Correção:** não reutilizar esses valores em nenhum ambiente; apagar ou mesclar a `origin/improvements`.
**Responsável:** Marina (histórico) e Caio (branch).

**🟡 3. Autoria das funcionalidades diverge da divisão oficial** (sem julgamento: pode ter havido pareamento).
Linhas atuais por autor (`git blame -w` em `dominio`, `aplicacao` e `apresentacao` de cada pacote):

| Funcionalidade | Dono oficial | Autoria no código |
|---|---|---|
| F-18 Anúncios | Caio | Davi 611 · Marina 168 · **Caio 0** |
| F-13 Fórum | Henrique | Davi 671 · Henrique 341 · Marina 233 · Caio 100 |
| F-14 Moderação | Henrique | Marina 1022 · Henrique 68 |
| F-01 Catálogo | Caio | Marina 843 · Caio 585 · Henrique 56 |
| F-16/F-17 | Davi | Davi (journal 391, estatísticas 308), Bruno 697 no journal (F-15) |
| F-02, F-04, F-10 | Lavínia | Lavínia (763, 561, 948) ✅ |
| F-11, F-08 | Bruno | Bruno (272, 237) ✅ |
| F-19, F-20 | Marina | Marina (1402, 1485) ✅ |

`git shortlog -sne`: Marina 96 · Caio 47 · Lavínia 39 · Davi 27 · Henrique 10 · Bruno 8 (todos os 6 aparecem; o
`.mailmap` une as identidades). **Correção:** combinar como cada um apresenta a parte que leva o seu nome; se
houve troca de tarefas, registrar no README. **Responsável:** grupo.

**🟡 4. Identidade por UUID, não por Value Object `XxxId`.** Não há nenhum `record XxxId` em `dominio/`. O README
assume a decisão ("Convenções do grupo que diferem do PetCollar"), e o CML usa `@PedidoId` etc. **Impacto:** o
professor usa `XxxId` no PetCollar; a divergência entre o CML e o código é visível. **Correção:** ter a justificativa
pronta (ou criar VOs para os agregados principais, o que é uma mudança grande perto da entrega).
**Responsável:** grupo.

**🟡 5. Numeração das RNs da F-19 e da F-20 nos `.feature` não é a das histórias.** As histórias têm 3 RNs por
funcionalidade; `f19_chat_negociacao.feature` comenta de RN 1 a RN 11, e `f20_pedido_checkout.feature`, de RN 1 a
RN 11. Por exemplo, a RN 1 oficial da F-20 (custódia) aparece como "RN 7" (`f20:95`). O CML segue a interna
(`game_tracker.cml:1451` "RN 9"). Além disso, `f14_moderacao.feature` e `f15_historico_journal.feature` não têm
comentário de RN (o README diz que todos têm). **Correção:** acrescentar nos comentários a RN oficial, como em
`# RN 1 (oficial) — retenção em custódia`, ou uma tabela de conversão no topo; comentar as RNs na F-14 e na
F-15. **Responsável:** Marina (F-19/F-20), Henrique (F-14), Bruno (F-15).

**🟡 6. CML e glossário × código: nomes divergentes.** Agregados do CML sem classe com o mesmo nome:
`CurrentlyPlaying` (código: `JogandoAgora`), `Biblioteca` (`ItemBiblioteca`), `PerfilPublico` (`PerfilFavoritos`),
`HistoricoConclusoes` (`RegistroDeConclusao`), `FeedbackSugestao` (`FeedbackDeSugestao`), `EstadoModeracao`
(`EstadoConteudo`), `LogModeracao` (`LogDeModeracao`), `InteresseLancamento` (`InteresseEmLancamento`) e
`Plataforma` (sem classe). Os comentários do CML citam `ISimilaridadeStrategy` e `IFormaPagamentoStrategy`
(`game_tracker.cml:32`), mas o código usa `SimilaridadeStrategy` e `EstrategiaDePagamento`. Dois padrões estão
"[previsto]" (`:37`, `:41`). O README chama `compartilhado` de shared kernel, mas o Context Map não tem
`Shared-Kernel` nem `Customer-Supplier`. **Impacto:** é justamente o que a linguagem onipresente deveria evitar.
**Correção:** renomear no CML (e no glossário) para os nomes do código, tirar os "[previsto]" e modelar o
`compartilhado` como Shared Kernel, se o grupo o defende como tal. **Responsável:** grupo.

**🟡 7. O README afirma um uso do Iterator que não existe.** O README diz que "a contagem de respostas visíveis da
moderação usa o mesmo percurso". O `grep -rn "arvoreDeRespostas\|Iterador" aplicacao infraestrutura` não encontra
nada; o único cliente é `apresentacao/forum/TopicoResponse.java:73`. **Correção:** ajustar o texto (ou usar de fato o
iterador na moderação). **Responsável:** Henrique.

**🟡 8. Observer apoiado no barramento do Spring.** Os sujeitos publicam pela porta `PublicadorDeEventos`, e a ligação
observador ↔ evento é fixa em `infraestrutura/eventos/OuvintesDeEventosSpring.java` (um `@EventListener` por
evento). Não há uma interface de observador comum nem `attach`/`detach`. A estrutura é defensável como publish-subscribe
(uma variante do Observer), mas um professor rigoroso pode dizer que "o Observer é o do Spring". **Correção:** ter a
explicação pronta, ou extrair uma interface `ObservadorDe<E>` que os dois observadores implementem.
**Responsável:** Davi.

**🟡 9. Mapa de histórias.** Cita "Buscar jogos na API externa (IGDB/RAWG)" (cartão 1.0), mas o código e o glossário
usam a Steam. Todos os cartões estão como "NOT READY" na entrega final, e há só a faixa "Release MVP", sem divisão em
releases. **Correção:** regerar o PNG e o PDF com "Steam", status coerente e, se quiserem, duas releases.
**Responsável:** grupo.

**🟡 10. Protótipo sem as capturas de algumas funcionalidades.** As 27 telas de `entregaveis/prototipo/telas/` não
incluem perfil (F-08), moderação (F-14), cadastro manual e desenvolvedora (F-01) nem avaliar negociação (F-21), embora
`prototipo.md` liste essas telas. **Correção:** capturar essas telas do site publicado, ou declarar no `prototipo.md`
quais não existem no protótipo. **Responsável:** Davi (autor do protótipo).

**🟡 11. Docker, PostgreSQL e telas não verificados nesta revisão.** O daemon do Docker não estava rodando, e um
PostgreSQL local já ocupa a porta 5432 (`lsof`), o que faria o `docker compose up` falhar nesta máquina. A API
foi testada com o perfil `h2` (detalhes na seção 6). **Correção:** antes da apresentação, rodar `docker compose up
--build` do zero, logar e percorrer as rotas da seção 5. **Responsável:** grupo.

### ⚪ Menores

1. **Controllers devolvem tipos do domínio:** `NotificacaoController.java:13,15` devolve `Notificacao` (record do
   domínio); `ConclusaoController.java:44` e `PerfilPublicoController.java:49` devolvem `ResumoJogoZerado`.
   Correção: DTO `record` na apresentação (Henrique, Bruno).
2. **Regra no controller:** `UsuarioController.java:110-121` valida o formato e o tamanho do avatar e do banner
   (F-08 RN 3); `PerfilPublicoController.java:61` valida o slot. Correção: mover para `AtualizarImagemPerfil` e para
   o domínio (Bruno).
3. **Eventos de domínio no pacote do consumidor:** `ReviewPublicada`, `JogoZerado` e `CompraConcluida` ficam em
   `dominio/journal/eventos/`, e não nos contextos que os publicam (o CML põe `ReviewPublicadaEvent` em
   `ContextoAvaliacao`) (Davi).
4. **Referência JPA entre agregados:** `RevisaoJournalJpa.java:28` tem `@ManyToOne` para `EntradaDeJournalJpa`,
   embora `RevisaoJournal` tenha repositório próprio (é outro agregado) (Bruno).
5. **Brechas do `ArquiteturaTest`:** não proíbe infraestrutura → apresentação nem domínio → `jakarta.validation`,
   `com.fasterxml`, `lombok`. O grep não encontrou nenhuma violação hoje, então a correção é só acrescentar as regras
   (grupo).
6. **Rotas do Angular sem guard:** `marketplace/meus`, `marketplace/novo`, `marketplace/:id/editar`, `forum/novo`,
   `forum/:id/editar` e `catalogo/:id/editar` (`app.routes.ts`, `marketplace.routes.ts:9-10,28`, `forum.routes.ts`).
   O backend recusa, mas a tela abre (Caio, Henrique).
7. **Javadoc desatualizado** em `ExecutarCenariosBddTest.java`, que ainda manda "remover a tag do topo do .feature".
8. **`docs/front-paridade.md:11`** mantém `TODO(grupo)` e foi atualizado pela última vez em 23/11.
9. **Frontend:** 8 avisos de budget de SCSS no `npm run build` e 16 vulnerabilidades no `npm ci` (1 crítica, 2 altas).
10. **Branch não mesclada:** `origin/improvements` (1 commit do Caio, 19/11, CSS e `.env.example`).
11. **`docs/checklist-entrega.md`** marca o requisito 1 como `TODO` (já está público).

## 4. Padrões de projeto

| Padrão | Classes | Funcionalidade | Responsável (README) | Autor no Git | É o padrão de verdade? | Usado? | Testado? |
|---|---|---|---|---|---|---|---|
| Strategy | `SimilaridadeStrategy` + `PorGenero`, `PorTag` e `PorEstudio`, combinadas por `CalculoSimilaridade` | F-10 | Lavínia | Lavínia | ✅ 3 implementações intercambiáveis | ✅ cálculo de similares | ✅ `SimilaridadeTest`, `f10` |
| Strategy | `EstrategiaDePagamento` + `PagamentoCartao`, `PagamentoPix` e `PagamentoSaldoCarteira`, escolhidas por `FormasDePagamento` | F-20 | Marina | Marina | ✅ | ✅ checkout | ✅ cenários da `f20` |
| Observer | `ObservadorEventosPlataforma`, `ObservadorEstatisticaJogo`, porta `PublicadorDeEventos`, `OuvintesDeEventosSpring` | F-16, F-17 | Davi | Davi (observadores) e Marina (ligação Spring) | 🟡 publish-subscribe sobre o Spring, sem interface de observador (🟡 8) | ✅ reviews, zerados, pedidos | ✅ `f16`, `f17` |
| Proxy (proteção) | `ConversasDoParticipante implements ConversaChatRepositorio` | F-19 | Marina | Marina | ✅ mesma interface, controla o acesso | ✅ casos de uso do chat | ✅ `ConversasDoParticipanteTest` |
| Proxy (cache) | `CapturasEmCache implements BuscadorDeCapturas` sobre `SteamCapturas` | F-01 | Caio | **Marina** | ✅ mesma interface, cache e fallback | ✅ `CatalogoConfig.java:22` | ✅ `CapturasEmCacheTest` |
| Template Method | `RotinaDePrazo` (`executar` final) + `ExpirarReservasVencidas`, `CancelarPedidosSemEnvio` e `LiberarCustodiaPorTolerancia` | F-19, F-20 | Marina | Marina | ✅ 3 subclasses | ✅ rotinas agendadas | ✅ `RotinaDePrazoTest` |
| Template Method | `FluxoAcaoModerativa` (`executar` final) + `AcaoSobreConteudo` | F-14 | Henrique | Henrique | 🟡 uma subclasse só; a variação fica num `switch` | ✅ `GerenciarModeracao.agir` | ✅ `f14` |
| Decorator | `IConteudoExibivel`, `ConteudoOriginal`, `SpoilerMascaradoDecorator` e `ConteudoRemovidoDecorator` (encadeados em `ConsultarJournal.java:131-133`) | F-15, F-14 | Bruno, Henrique | Bruno (spoiler) e **Marina** (removido, interface) | ✅ mesma interface, empilháveis | ✅ journal, fórum | ✅ `JournalRegrasTest`, `f14`, `f15` |
| Iterator | `IteradorDeRespostas implements Iterator` e `TopicoDeForum.arvoreDeRespostas()` | F-13 | Henrique | **Marina** | ✅ percurso em profundidade sem expor a lista | ✅ só em `TopicoResponse.java:73` (🟡 7) | ✅ `IteradorDeRespostasTest`, `f13` |

**Regra 1 (todos os seis aparecem):** ✅ cumprida.

**Regra 2 (cada integrante tem um padrão numa funcionalidade dele):**

| Integrante | Pelo README | Pela autoria no Git |
|---|---|---|
| Lavínia | Strategy (F-10) | ✅ |
| Marina | Strategy, Proxy, Template Method (F-19/F-20) | ✅ |
| Davi | Observer (F-16/F-17) | ✅ (a ligação com o Spring é da Marina) |
| Bruno | Decorator (F-15) | ✅ `SpoilerMascaradoDecorator` |
| Henrique | Template Method, Decorator, Iterator | 🟡 só o Template Method, com uma subclasse |
| Caio | Proxy (F-01) | ❌ escrito pela Marina |

## 5. Matriz funcionalidade × RN × cenário × tela

Cenários: comentário `# RN` e linha no `.feature`. Tela: rota do Angular. A coluna "funciona?" não foi verificada no
navegador (ver 🟡 11); o build compila todas as rotas.

| F | `.feature` | RN 1 | RN 2 | RN 3 | Extras | Consulta | Rota |
|---|---|---|---|---|---|---|---|
| F-01 | `f01_catalogo_jogos` | ✅ :7 | ✅ :26 | ✅ :48 | — | ✅ :90 | `/catalogo`, `/catalogo/novo`, `/admin/catalogo/base` |
| F-02 | `f02_reviews` | ✅ :21 | ✅ :32 | ✅ :48 | — | ✅ :55 | `/catalogo/:id` (reviews) |
| F-04 | `f04_listas_personalizadas` | ✅ :13 | ✅ :30 | ✅ :47 | — | ✅ :53 | `/biblioteca/listas` |
| F-06 | `f06_wishlist` | ✅ :9 | ✅ :22 | ✅ :28 | — | ✅ :38 | `/biblioteca/wishlist` |
| F-07 | `f07_currently_playing` | ✅ :20 | ✅ :21 | ✅ :9 | — | ✅ :39 | `/biblioteca/jogando-agora` |
| F-08 | `f08_perfil_favoritos` | ✅ :13 | ✅ :39 | ✅ :55 | RN 4 ✅ :45 | ✅ :78 | `/perfil`, `/perfil/editar` |
| F-10 | `f10_similaridade` | ✅ :6 | ✅ :17 (15 → não; 16 → rebaixa) | ✅ :48 | — | ✅ :59 | `/catalogo/:id` (similares) |
| F-11 | `f11_conclusoes` | ✅ :17 | ✅ :26 | ✅ :56 | — | ✅ :75 | `/biblioteca/zerados` |
| F-12 | `f12_lancamentos` | ✅ :6 | ✅ :23 | ✅ :42 | — | ✅ :55 | `/lancamentos` |
| F-13 | `f13_forum` | ✅ :18 | ✅ :29 | ✅ :45 | Iterator :85 | ✅ :57 | `/forum` |
| F-14 | `f14_moderacao` (sem comentários de RN) | ✅ "Jogador comum não acessa", "Ocultar exige justificativa" | ✅ "há um log imutável" | ✅ "Remover resposta mantém filhas" | denúncia, 18+, advertência | 🟡 só a recusa da fila | `/moderacao` |
| F-15 | `f15_journal`, `f15_historico_journal` | ✅ :14 | ✅ :25 | ✅ :41 | RN 4 ✅ :110-117 · RN 5 ✅ (histórico) | ✅ :52 | `/journal` |
| F-16 | `f16_timeline_automatica` | ✅ :19 | ✅ :26 | ✅ :32 | — | ✅ :38 | `/timeline` |
| F-17 | `f17_estatisticas` | ✅ :5 | ✅ :31 | ✅ :37, :48 | — | ✅ | `/estatisticas`, ficha em `/catalogo/:id` |
| F-18 | `f18_anuncios_marketplace` | ✅ :9 | ✅ :22 | ✅ :33 | — | ✅ :49 | `/marketplace`, `/marketplace/novo` |
| F-19 | `f19_chat_negociacao` | ✅ interna RN 1 e 2 (:6, :25) | ✅ interna RN 6 a 9 (:63–:115) | ✅ interna RN 3 (:33) | RN internas 4, 5, 10, 11 | ✅ :154 | `/marketplace/mensagens` |
| F-20 | `f20_pedido_checkout` | ✅ interna RN 7 (:95) | ✅ interna RN 8 e 9 (:117, :133) | ✅ interna RN 11 (:159) | RN internas 1–6, 10 | ✅ :167 | `/marketplace/checkout`, `/marketplace/pedidos` |
| F-21 | `f21_reputacao` | ✅ :6 | ✅ :17 | ✅ :35 | — | ✅ :43 | `/marketplace/pedidos`, `/marketplace/vendedores/:id` |

**Limites conferidos no domínio** (todos iguais às histórias): 5 jogos em andamento (`JogandoAgora.java:9`),
slots 1 a 4 (`PerfilFavoritos.java:67`), 100 itens (`ListaPersonalizada.java:27`), bio de 500
(`Usuario.java:13`), mais de 15 negativos (`SimilaridadeJogo.java:126`, com `>`), edição em 48 h
(`TopicoDeForum.java:24`), 3 imagens (`EntradaDeJournal.java:28`), 3 reviews (`EstatisticaJogo.java:25`), 3 dias
úteis (`PedidoMarketplace.java:22`), custódia de 7 dias (`:23`), 15 dias para avaliar
(`AvaliacaoMarketplace.java:22`) e reserva de 48 h (`PropostaNegociacao.java:21`).

**Linguagem onipresente (amostra):**

| Termo do glossário | Código | CML | `.feature` | Tela |
|---|---|---|---|---|
| Review / Nota por Categoria | `Review`, `NotaPorCategoria` | ✅ | ✅ | ✅ |
| Lista Personalizada / Item da Lista | `ListaPersonalizada`, `ItemDaLista` | ✅ | ✅ | ✅ |
| Currently Playing | `JogandoAgora` ❌ | `CurrentlyPlaying` | ✅ | "Em andamento" ❌ |
| Registro de Conclusão | `RegistroDeConclusao` | `HistoricoConclusoes` ❌ | ✅ | "Zerados" |
| Perfil Público / Favorito | `PerfilFavoritos` ❌ | `PerfilPublico` | ✅ | ✅ |
| Feedback de Sugestão | `FeedbackDeSugestao` | `FeedbackSugestao` ❌ | ✅ | ✅ |
| Log de Moderação | `LogDeModeracao` | `LogModeracao` ❌ | ✅ | ✅ |
| Interesse em Lançamento | `InteresseEmLancamento` | `InteresseLancamento` ❌ | ✅ | ✅ |
| Plataforma | (sem classe) ❌ | `Plataforma` | — | campo de texto |
| Anúncio / Proposta / Conversa | `AnuncioMarketplace`, `PropostaNegociacao`, `ConversaChat` | ✅ | ✅ | ✅ |
| Custódia / Carteira | `StatusPagamento.EM_CUSTODIA`, `Carteira` | ✅ | ✅ | ✅ |
| Entrada Automática / Tipo de Origem | `TipoOrigem` | ✅ | ✅ | ✅ |

## 6. Resultado dos builds

| Comando | Resultado |
|---|---|
| `cd backend && ./mvnw clean verify` | ✅ BUILD SUCCESS. **419 testes** pelo Surefire (0 falhas, 0 erros, 0 ignorados), dos quais 7 do ArchUnit. Cucumber: **277 cenários executados**, 0 com falha, 0 ignorados, 0 indefinidos (`target/cucumber-relatorio.html`, 2,9 MB). O Surefire conta a suíte do Cucumber como 254. Logs esperados de `ERROR` vêm do cenário de falha da `RotinaDePrazo` |
| `cd frontend && npm ci` | ✅, com 16 vulnerabilidades (13 moderadas, 2 altas, 1 crítica) |
| `npm test` | ✅ 12 arquivos, **32 testes** passando |
| `npm run build` | ✅ bundle inicial de 422 kB (114 kB transferidos), **8 avisos** de budget de SCSS (`perfil.page.scss` 8,6 kB, `cadastro-jogo.page.scss` 8,1 kB…) |
| `docker compose up --build -d` | **Não verificado:** o daemon do Docker estava parado, e há um PostgreSQL local na porta 5432 |
| API com o perfil `h2` (`java -jar … --spring.profiles.active=h2`) | ✅ subiu em 5,4 s. `GET /api/status` → `UP`. Login de `admin@gametracker.local` → JWT. Cadastro de jogador e lista criada (201). A segunda lista com o mesmo título devolve **422** `{"title":"Regra de negócio violada","detail":"Você já possui uma lista com este título"}` (`ProblemDetail`, F-04 RN 1) |
| Protótipo publicado | ✅ `https://pearl-spent-94260914.figma.site/` → HTTP 200 sem login |

## 7. O que depende de pessoas, não de código

- **Acesso do professor:** ✅ o repositório já é público. Falta só atualizar `docs/checklist-entrega.md:10`.
- **Protótipo:** ✅ publicado. Falta capturar as telas de F-08, F-14, F-01 (cadastro e desenvolvedora) e F-21, ou
  dizer que não existem.
- **Segredos:** não reutilizar a chave JWT nem a senha `admin12345` que ficaram no histórico (`6f8d683`, `147fb87`).
- **Interações de IA faltantes:** Lavínia, Henrique e Bruno (tudo); Caio e Marina (as exportações das conversas);
  assinaturas de 5 dos 6; corrigir o escopo declarado pela Marina (🔴 2).
- **Slides:** criar `entregaveis/apresentacao/` ou tirar o link do README.
- **Ensaio:** rodar o Docker do zero numa máquina sem PostgreSQL local e percorrer as rotas da seção 5.

## 8. Perguntas prováveis do professor

| Pergunta | Onde está a resposta / como responder |
|---|---|
| "Caio, mostre o padrão que você implementou." | Hoje: `CapturasEmCache` (Proxy de cache), mas commitado pela Marina. Prepare a explicação ou implemente um padrão próprio (🔴 3). |
| "Henrique, por que `FluxoAcaoModerativa` é Template Method se tem uma subclasse e um `switch`?" | `GerenciarModeracao.java:125-200`. Melhor refatorar para uma subclasse por ação (🔴 3). |
| "Onde estão as conversas com a IA de vocês?" | `entregaveis/ia/interacoes/`: hoje faltam 3 integrantes e as exportações (🔴 1). |
| "A declaração diz que a IA só mexeu na F-19 e na F-20. E estes commits na moderação e no catálogo?" | Corrigir a declaração antes da entrega (🔴 2). |
| "Por que os Ids são UUID e não Value Objects?" | README, "Convenções do grupo que diferem do PetCollar". Argumento: consistência e simplicidade; o tipo do Id não carrega regra. |
| "O Observer de vocês é o do Spring?" | `PublicadorDeEventos` (porta no domínio), observadores Java puro na aplicação, `OuvintesDeEventosSpring` como adaptador. Explicar por que a entrega na mesma transação (F-16 RN 1) e depois do commit (F-17 RN 1) exige dois modos. |
| "Por que um só módulo Maven, e não um por camada?" | README, "Por que um módulo Maven só"; `ArquiteturaTest` com 7 regras rodando no `verify`. |
| "Cadê o Shared Kernel no Context Map?" | Não está no CML (🟡 6): modelar `compartilhado` ou deixar de chamá-lo de shared kernel. |
| "O `CurrentlyPlaying` do glossário é qual classe?" | `JogandoAgora`: alinhar os nomes (🟡 6). |
| "A RN 7 da F-20 no `.feature` é qual RN da história?" | A RN 1 oficial (custódia): incluir a conversão (🟡 5). |
| "Como vocês garantem que a review apaga as notas em cascata?" | `ReviewJpa.java:57` (`cascade = ALL, orphanRemoval = true`) e `f02_reviews.feature:48`. |
| "E o log de moderação imutável?" | `LogModeracaoJpa.java:21` (`@Immutable`) e o cenário "Decisão procedente gera log", em `f14_moderacao.feature`. |
| "O mapa fala em IGDB/RAWG; qual API vocês usam?" | A Steam (`SteamCapturas`, `app.catalogo.steam-url`). Regerar o mapa (🟡 9). |
