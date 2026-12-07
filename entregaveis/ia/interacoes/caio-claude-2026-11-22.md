# Caio Ferreira · Claude · 27/10 a 05/12/2026

| | |
|---|---|
| Integrante | Caio Ferreira |
| Ferramentas | Claude (Anthropic), pelo navegador; Claude Code com Claude Haiku 5.5; GitHub Copilot (coautor do commit `7a73b90`) |
| Datas | 27/10, 03/11, 08/11, 14/11, 16/11, 18/11, 19/11, 22/11, 24/11, 30/11, 02/12 e 05/12/2026 |
| Branches | `feat/f01-catalogo-api`, `feat/f05-jogando-agora`, `feat/f4-wishlist`, `fix/correcoes-wishlist`, `fix/caio-correcoes`, `improvements`, `style/melhorias`, `feat/biblioteca-perfil`, `feat/f15-anuncios`, `feat/cadastrar-jogo-manual` |
| Conversa completa | Exportadas ao lado deste arquivo: [`caio-claude-haiku-2026-12-02.txt`](caio-claude-haiku-2026-12-02.txt) (commit `15f2f90`) e [`caio-claude-haiku-2026-12-05.txt`](caio-claude-haiku-2026-12-05.txt) (revisão dos PRs). A conversa com o GitHub Copilot do commit `7a73b90` não pode ser exportada: o registro foi apagado. |

## O que foi pedido

Implementar as funcionalidades atribuídas ao Caio no PDF da atividade: F-01 (catálogo e importação), F-06 (wishlist), F-07 (Currently Playing) e F-18 (anúncios do Marketplace). Além disso, corrigir bugs apontados no perfil público, na biblioteca e na sessão de login. Depois de 22/11, o trabalho passou também pelo cadastro manual de jogos, pelos cadastros base (desenvolvedora e gênero) e pelos fluxos administrativos.

## O que foi feito e aproveitado

| Data | Funcionalidade | Resultado | Commits |
|---|---|---|---|
| 27/10 | F-01 | Catálogo com importação via API e cadastro manual | 1f3c7f2 |
| 03/11 | Tema | Tema escuro aplicado conforme o protótipo do Figma | 68c6d90, f88f580 |
| 08/11 | F-07 | Marcação de "Currently Playing" com limite de 5 jogos; página de detalhe do jogo com galeria de capturas da Steam; cadastro de admin e desenvolvedor feito por administrador | ab502cc, 079e0e4, d5f85cb |
| 14/11 | Perfil e home | Página de perfil, edição de perfil, página inicial, rotas na barra lateral e imagens nos tópicos | 346acf5, c20f702, 4c52c08, 58ae2ce, c327e31, 89cdb2e, afa5794 |
| 16/11 | Perfil e interface | Foto de perfil e banner; ajustes de CSS em cards, jogos, fórum e avatar | f53f1f3, e936c58, d8b1dbb, 01dc5a2, 959bcd4, 7b714a0 |
| 18/11 | F-06 | Wishlist com prioridade, ordenação e API | d0f6b89, 76905a5 |
| 18/11 | Correções | Ajustes na wishlist e no perfil do Caio; correções da revisão do PR #28 | 2093c2e, 5bed580, 2fe14dc |
| 19/11 | Estilo | Melhorias visuais e de layout | 5e9e7d0, 147fb87 |
| 22/11 | Perfil público | Biblioteca e zerados no perfil público; sessão mantida entre abas | 0db2db3, 8071105 |
| 22/11 | F-08 e F-15 | Regras de biblioteca nos cenários BDD (RN 4 da F-08 e journal da F-15) e arquivo de IA desta entrega | 2916e75 |
| 22/11 | F-18 | Branch criada para anúncios do Marketplace (`feat/f15-anuncios`); sem commits próprios de implementação | sem commits |
| 24/11 | Cadastro manual | Telas de cadastro manual, cadastro de desenvolvedora e cadastro de gênero | b60fc2f |
| 30/11 | Administração | Fluxos administrativos completados. Feito com o **GitHub Copilot** (coautoria no commit). A conversa foi apagada e não pode ser exportada. As tentativas com o Claude nesse dia não rodaram (saldo insuficiente). | 7a73b90 |
| 02/12 | Catálogo | Revisão da arquitetura da branch e ajustes do cadastro manual e dos cadastros base, com o **Claude Haiku 5.5** (conversa em [`caio-claude-haiku-2026-12-02.txt`](caio-claude-haiku-2026-12-02.txt)). Commit com coautoria do Claude Haiku 5.5 | 15f2f90 |
| 05/12 | Merge | Merge do PR #39 (cadastro manual) e do PR #41 (histórico do journal) | 1cb4f53, ad42635 |

Com apoio da IA, foram corrigidas funcionalidades do backend e ajustado o CSS do frontend. As mudanças de regra de negócio (biblioteca obrigatória para favoritos e entradas do journal, e registro de zerado com inclusão automática na biblioteca) foram propostas na branch da biblioteca e registradas como RN 4 da F-08 e RN 4 da F-15 nas histórias, no CML e na descrição do domínio.

## Como foi revisado

- `mvn verify` no backend: BUILD SUCCESS, com 424 testes, 0 falhas, 0 erros e 0 ignorados (declarado na sessão de 22/11).
- As regras novas da biblioteca foram documentadas nas histórias, no CML e na descrição do domínio antes do merge.
- Os diffs foram lidos antes de cada commit.
- `TODO(Caio)`: registrar como foi revisado o trabalho de 24/11 a 05/12 (cadastro manual, administração e ajustes de 02/12), incluindo se `mvn verify` foi rodado nesses commits.
