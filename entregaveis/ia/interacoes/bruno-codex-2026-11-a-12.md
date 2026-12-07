# Bruno Mayer · OpenAI Codex · 17/11 a 06/12/2026

| | |
|---|---|
| Integrante | Bruno Mayer |
| Ferramenta | OpenAI Codex, no VS Code |
| Datas | 17/11, 18/11, 30/11 e 06/12/2026 |
| Branches | `feat/f8-conclusoes`, `feat/f6-favoritos-perfil`, `feat/f12-journal`, `feat/f12-historico-journal` |
| Conversa completa | `TODO(Bruno)`: exportar ou compartilhar as conversas originais do Codex e anexá-las a este diretório |

## O que foi pedido

Implementar as funcionalidades atribuídas ao Bruno: F-08 (registros de jogos zerados), F-06 (favoritos e personalização do perfil público) e F-12 (journal individual). Depois, ampliar a F-12 com histórico de revisões textuais e restauração de versões, mantendo as regras de propriedade, anexos e spoilers.

## O que foi feito e aproveitado

| Data | Funcionalidade | Resultado | Commits |
|---|---|---|---|
| 17/11 | F-08 | Registros de conclusão, edição e exclusão, com integração às estatísticas e aos eventos do journal | `0f1dab6` |
| 18/11 | F-06 | Favoritos ordenados em até quatro posições e personalização do perfil público | `17d1a3e` |
| 18/11 | F-12 | Journal com criação, edição e exclusão, filtros, tags, anexos e sinalização de spoilers | `e5dc07c` |
| 30/11 | F-12 | Histórico textual das entradas e restauração de uma revisão como nova versão | `1ec0936` |
| 30/11 | F-12 | Ajuste da exibição dos anexos para evitar a imagem duplicada no cartão | `934d42d` |

Com apoio do Codex, foram implementados e ajustados o backend, a interface e a documentação dessas funcionalidades. Na F-12, o histórico registra versões anteriores do texto e permite restaurá-las sem substituir as imagens atuais. As regras foram baseadas na descrição da funcionalidade e nas histórias do grupo.

## Como foi revisado

- O projeto foi compilado e executado para validar os fluxos pela interface.
- Os fluxos de favoritos, perfil, journal, anexos, spoilers e histórico foram conferidos manualmente pelo integrante; a F-12 também foi apresentada e validada pelo professor.
- As alterações foram revisadas e entregues por Pull Requests, com commits próprios nas branches das funcionalidades.
