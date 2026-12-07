# Marina Hoffmann · Claude e Claude Code · 23/10 a 06/12/2026

| | |
|---|---|
| Integrante | Marina Hoffmann |
| Ferramentas | Claude (Anthropic), pelo navegador, no planejamento; Claude Code (Anthropic), no VS Code, no restante |
| Datas | 23/10, 08/11, 11 a 19/11, 23/11 e 06/12/2026 |
| Branches | `chore/elevar-entrega`, `chore/entrega-final`, `feat/biblioteca-perfil`, `docs/revisao-final-ajustes` |
| Conversa completa | Planejamento (23/10): [conversa compartilhada](https://claude.ai/share/99c46a1d-f672-4ec6-b597-0db10cbe2815) e o documento gerado, exportado em [marina-claude-planejamento-2026-10-23.md](marina-claude-planejamento-2026-10-23.md) ([original](https://claude.ai/artifact/CeMRHUNYMBJ5ahtPqjAB5d)). As 8 sessões do Claude Code estão exportadas na seção "Conversas exportadas" |

## O que foi pedido

Em 23/10, no Claude pelo navegador, o planejamento das tarefas do grupo: divisão das funcionalidades, ondas de
entrega, dependências, definição de pronto, padrões de projeto por integrante e inconsistências das histórias.

Um roteiro em fases para "elevar e organizar o projeto para a entrega final", usando o PetCollar como
referência: diagnóstico, higiene do repositório, arquitetura limpa e DDD, funcionalidades pendentes,
padrões de projeto, apresentação web e entregáveis.

Na sessão de 17/11, o escopo de código ficou restrito às funcionalidades da Marina (F-19 e F-20). Nas sessões de
18 e 19/11, o escopo foi ampliado: com o Claude Code, Marina também alterou código de funcionalidades de colegas,
para fechar regras pendentes, implementar padrões de projeto e alinhar o frontend ao protótipo. Esses commits estão
listados na tabela abaixo, com a funcionalidade e o integrante responsável. Em 06/12, a IA fez a revisão final do
repositório (`docs/revisao-final.md`) e alinhou o CML e o glossário ao código.

## O que foi feito e aproveitado

### Planejamento

| Data | Resultado | Arquivo |
|---|---|---|
| 23/10 | Plano de tarefas em 5 ondas (T01 a T35), com responsáveis, dependências, definição de pronto e padrões de projeto | [marina-claude-planejamento-2026-10-23.md](marina-claude-planejamento-2026-10-23.md) |

### Funcionalidades da Marina (F-19 e F-20)

| Data | Resultado | Commits |
|---|---|---|
| 17/11 | Portas `ExecutorDeTransacao` e `PublicadorDeEventos`; aplicação da negociação e dos pedidos sem Spring, com wiring em `NegociacaoConfig`/`PedidosConfig`; nova regra no ArchUnit | `e4e9ca3`, `5c4b411` |
| 17/11 | Proxy de proteção `ConversasDoParticipante` (F-19 RN 3) e Template Method `RotinaDePrazo` (prazos da F-19 e da F-20), com testes | `5c4b411` |
| 17/11 | RN da custódia da F-20 alinhada na história (prazo contado do envio) | `51ffbf0` |

### Funcionalidades de colegas

| Data | Funcionalidade (responsável) | Resultado | Commits |
|---|---|---|---|
| 18/11 | F-01 (Caio) e F-12 (Henrique) | O catálogo avisa a desativação do jogo por evento, e os lançamentos reagem | `1352370` |
| 18/11 | F-01 (Caio) | Exclusão definitiva de jogo sem vínculos e lógica com vínculos (RN 3); regra do ArchUnit para o catálogo não depender de quem o referencia | `9239d20`, `bd5c188` |
| 19/11 | F-01 (Caio) | Padrão **Proxy** de cache nas capturas da Steam (`CapturasEmCache`) | `1438192` |
| 18/11 | F-06 e F-07 (Caio) | Steps Cucumber da wishlist e do Currently Playing; correções da revisão do PR #28; wishlist ligada às estatísticas da F-17 | `2e82faa`, `0b59ec8`, `b358c00` |
| 18/11 | F-13 (Henrique) | Padrão **Iterator** nas respostas encadeadas (`IteradorDeRespostas`) | `9d29626` |
| 18/11 | F-14 (Henrique) | Regras da moderação levadas para o domínio; moderação de entradas do journal; Decorator `ConteudoRemovidoDecorator` e a interface `IConteudoExibivel` | `23b77de`, `c0c89da` |
| 18/11 | F-15 (Bruno) | Listagem do journal sem consultar o mesmo jogo várias vezes | `fcbd1df` |
| 18/11 | F-16 e F-17 (Davi) e todos os contextos | Casos de uso de todos os contextos sem dependência do Spring; `OuvintesDeEventosSpring` liga os eventos aos observadores da timeline e das estatísticas | `4f4abbb` |
| 18/11 | F-17 (Davi) e biblioteca | API de estatísticas da comunidade, busca global e resumo da biblioteca | `b13976f` |
| 18 e 19/11 | Frontend de todas as funcionalidades | Shell e telas no padrão do protótipo (início, biblioteca, journal, listas, notificações, comunidade, marketplace, detalhe do jogo, perfil), com testes | `acb4a3d`, `9a90f79`, `d14f477`, `e567e45`, `fa7baf6`, `fbd16b1`, `398fa5a` |
| 23/11 | Biblioteca no perfil público (Caio), F-08 e F-15 (Bruno) | Ajustes da revisão do PR #38, do Caio | `28f7fce` |

### Repositório, infraestrutura e entregáveis

| Data | Resultado | Commits |
|---|---|---|
| 17/11 | Diagnóstico da entrega (`docs/diagnostico.md`) | `f3b828f` |
| 17/11 | `.env.backup` fora do Git, `.env.example` documentado, uploads fora do Git, `docker compose` com banco, backend e frontend | `6f8d683`, `7781311`, `2b2ddf8` |
| 17/11 | CML validado com o parser do Context Mapper (de 14 erros para 0) e Context Map completado | `4640b4b` |
| 17 a 19/11 | Estrutura de `entregaveis/`, glossário, README, `docs/api.md`, `docs/checklist-entrega.md`, `.mailmap`, paridade com o protótipo e responsáveis pelos padrões | `544da33`, `9849574`, `dfd5ca3`, `1a78da9`, `0eff1ca`, `eb218d5`, `584e24a` |
| 06/12 | Revisão final do repositório; CML e glossário alinhados aos nomes do código; README sem a seção de slides; esta declaração atualizada | `docs/revisao-final-ajustes` |

## Como foi revisado

- Cada fase terminou com `./mvnw verify` verde (JUnit, ArchUnit e Cucumber), além de `npm test` e `npm run build`
  quando o frontend mudou.
- Nas funcionalidades de colegas, os `.feature` vieram das histórias do grupo; a IA não criou regras de negócio. As
  mudanças entraram por Pull Request.
- O Docker foi testado de ponta a ponta em 17/11: frontend, rota do Angular, API e login pelo Nginx.

## Conversas exportadas

Cada sessão do Claude Code exportada do histórico local, com as mensagens da Marina e as respostas do Claude.

| Data | Assunto | Arquivo |
|---|---|---|
| 23/10 | Planejamento das tarefas (Claude pelo navegador) | [marina-claude-planejamento-2026-10-23.md](marina-claude-planejamento-2026-10-23.md) e [conversa compartilhada](https://claude.ai/share/99c46a1d-f672-4ec6-b597-0db10cbe2815) |
| 08/11 | Conflitos do merge do PR #6 | [marina-claude-code-2026-11-08-c45e793c.md](marina-claude-code-2026-11-08-c45e793c.md) |
| 11/11 | Desenvolvimento da F-19 e da F-20 | [marina-claude-code-2026-11-11-0ed5d46d.md](marina-claude-code-2026-11-11-0ed5d46d.md) |
| 17/11 | Elevar e organizar o projeto para a entrega | [marina-claude-code-2026-11-17-934355ec.md](marina-claude-code-2026-11-17-934355ec.md) |
| 18/11 | Revisão do PR #28 | [marina-claude-code-2026-11-18-996ce73c.md](marina-claude-code-2026-11-18-996ce73c.md) |
| 18/11 | Entrega final: requisitos e frontend fiel ao protótipo | [marina-claude-code-2026-11-18-feec3ac4.md](marina-claude-code-2026-11-18-feec3ac4.md) |
| 19/11 | Remoção da pasta de apresentação | [marina-claude-code-2026-11-19-492182cc.md](marina-claude-code-2026-11-19-492182cc.md) |
| 23/11 | Conferência das alterações do Caio e do PR dele | [marina-claude-code-2026-11-23-63fee3ac.md](marina-claude-code-2026-11-23-63fee3ac.md) |
| 06/12 | Revisão final do repositório | [marina-claude-code-2026-12-06-8178aa89.md](marina-claude-code-2026-12-06-8178aa89.md) |
