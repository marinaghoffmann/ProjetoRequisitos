# Declaração de uso de Inteligência Artificial

**Projeto:** Game Tracker. Disciplina de Requisitos, Projeto de Software e Validação, CESAR School.

O grupo declara que **usou ferramentas de IA generativa** no desenvolvimento do projeto, nas condições
descritas abaixo. As interações registradas ficam em [`interacoes/`](interacoes/).

> `TODO(grupo)`: cada integrante revisa e completa a sua linha nas tabelas. Não deixem nenhuma linha
> genérica: o professor pediu as interações reais.

## 1. Ferramentas usadas

| Ferramenta | Quem usou | Para quê |
|---|---|---|
| Claude (Anthropic), pelo navegador; Claude Code (Anthropic) | Marina Hoffmann | Planejamento das tarefas do grupo em 23/10 ([conversa](https://claude.ai/share/99c46a1d-f672-4ec6-b597-0db10cbe2815)); F-19 e F-20 (camada de aplicação, padrões Proxy e Template Method); também código de funcionalidades de colegas: F-01 (exclusão lógica e definitiva, Proxy de cache da Steam), F-06 e F-07 (steps Cucumber e correções), F-12 (lançamentos reagindo à desativação do jogo), F-13 (Iterator das respostas), F-14 (regras da moderação no domínio e Decorator de conteúdo removido), F-15 (listagem do journal), F-16 e F-17 (casos de uso sem Spring e ligação dos observadores) e o frontend no padrão do protótipo; diagnóstico, CML, Docker, revisão final e documentação (ver [registro](interacoes/marina-claude-code-2026-11-17.md)) |
| `TODO(grupo)` | Lavínia Maranhão | `TODO(grupo)` |
| Claude (Anthropic), pelo navegador; GitHub Copilot; Claude Haiku 5.5 | Caio Ferreira | F-01 (catálogo e importação), F-06 (wishlist), F-07 (Currently Playing), biblioteca no perfil e ajustes de CSS (ver [registro](interacoes/caio-claude-2026-11-22.md)); fluxos administrativos com o Copilot (`7a73b90`) e revisão e ajustes do cadastro manual com o Claude Haiku 5.5 (`15f2f90`, conversa em [registro do Caio](interacoes/caio-claude-2026-11-22.md#conversa-02-12)). A conversa com o Copilot não pode ser exportada: o registro foi apagado. |
| Claude (Anthropic) e Claude Code | Davi Marques | Backend, steps BDD, telas e documentação da F-18 (anúncios), da F-13 (fórum), da F-17 (estatísticas), da F-16 (journal automático) e da F-21 (reputação); ligação da wishlist (F-06) às estatísticas (ver [registro](interacoes/davi-claude-2026-10-a-11.md)) |
| Figma e Figma Make | Davi Marques | Protótipo e exportação do protótipo funcional |
| `TODO(grupo)` | Henrique Brito | `TODO(grupo)` |
| OpenAI Codex | Bruno Mayer | F-08 (registros de conclusão), F-06 (favoritos e perfil público) e F-12 (journal, anexos, spoilers e histórico textual de revisões); apoio a testes manuais e documentação (ver [registro](interacoes/bruno-codex-2026-11-a-12.md)) |

## 2. Em quais artefatos e fases

Marque com X onde houve uso de IA. Deixe em branco onde não houve.

| Artefato / fase | Uso de IA | Observação |
|---|---|---|
| Histórias de usuário e regras de negócio | `TODO(grupo)` | |
| Descrição do domínio (linguagem onipresente) | X | Marina: glossário alinhado ao código do marketplace (17/11) e aos nomes do código e do CML (06/12). `TODO(grupo)`: dizer se o texto original usou IA |
| Mapa de histórias | `TODO(grupo)` | |
| Protótipo (Figma Make) | X | O Figma Make é uma ferramenta de geração assistida por IA. Davi: protótipo no Figma e exportação do protótipo funcional com o Figma Make |
| Modelo CML (Context Mapper) | X | Marina: correção de sintaxe e do Context Map em 17/11/2026 e alinhamento dos nomes ao código em 06/12/2026 |
| Cenários BDD (`.feature`) | X | Davi: steps da F-18, F-13, F-16, F-17 e F-21 (os `.feature` vieram das histórias do grupo); `TODO(grupo)` para as demais |
| Código do backend | X | F-19 e F-20 (Marina), e também F-01, F-06, F-07, F-12, F-13, F-14, F-15, F-16 e F-17 (Marina, ver o registro dela); F-18, F-13, F-16, F-17 e F-21 (Davi); F-08, F-06 e F-12 (Bruno); `TODO(grupo)` para as demais |
| Código do frontend | X | Marina: shell e telas de todas as funcionalidades no padrão do protótipo (18 e 19/11); Davi: telas do marketplace (F-18), fórum (F-13), timeline (F-16), ficha de estatísticas (F-17) e perfil do vendedor (F-21); Bruno: telas de favoritos, perfil público e journal; `TODO(grupo)` para as demais |
| Infraestrutura (Docker) | X | `docker-compose.yml` e Dockerfiles em 17/11/2026 |
| README e documentação | X | README, `docs/` e esta pasta em 17/11/2026; documentação da API e das regras da F-18, F-13, F-16, F-17 e F-21 (Davi); descrição e registro de uso de IA nas F-08, F-06 e F-12 (Bruno) |

## 3. Como o resultado foi revisado

- Todo código gerado ou alterado com IA passou pelo build completo (`./mvnw verify`, com JUnit, ArchUnit e os
  cenários Cucumber, além de `npm test` e `npm run build`) antes do commit.
- As regras de negócio vêm das histórias do grupo (`entregaveis/historias/`) e dos `.feature`. A IA não
  definiu regras novas: quando houve dúvida, o grupo decidiu e o texto foi alinhado ao código.
- As mudanças entram por Pull Request e passam pela revisão de pelo menos um colega (`CONTRIBUTING.md`).
- Davi: cada funcionalidade foi conferida contra as regras de negócio da história e os cenários do `.feature`, com
  `./mvnw verify` verde antes de cada commit; o código entrou por Pull Request e o diff foi lido antes de abrir cada um.
- Bruno: compilou e executou o projeto, conferiu manualmente os fluxos das F-08, F-06 e F-12 pela interface e apresentou a F-12 ao professor para validação; as alterações foram submetidas em Pull Requests.
- `TODO(grupo)`: cada integrante descreve aqui, em uma frase, como revisou o que a IA produziu para ele.

## 4. Responsáveis

| Integrante | Assinatura (nome completo) |
|---|---|
| Marina Hoffmann | Marina Hoffmann Guimarães |
| Lavínia Maranhão | `TODO(grupo)` |
| Caio Ferreira | Caio Ferreira |
| Davi Marques | Davi Marques Oliveira |
| Henrique Brito | `TODO(grupo)` |
| Bruno Mayer | Bruno Mayer |
