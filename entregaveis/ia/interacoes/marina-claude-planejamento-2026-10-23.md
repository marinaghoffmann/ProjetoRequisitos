> **Registro de interação com IA (Marina Hoffmann · Claude · 23/10/2026).** Documento gerado na conversa com o
> Claude em que o grupo planejou as tarefas do projeto. Exportado sem alterações do documento original
> (https://claude.ai/artifact/CeMRHUNYMBJ5ahtPqjAB5d); a conversa completa está em
> https://claude.ai/share/99c46a1d-f672-4ec6-b597-0db10cbe2815. A numeração das funcionalidades (F1 a F18)
> é a interna do grupo, a mesma da coluna "Nº grupo" do README.

# Game Tracker — Planejamento de tasks

23/10/2026 · Marina Hoffmann Guimarães

## Visão geral

O projeto roda em 5 ondas: a Onda 0 cria a base comum (repositório, Usuário, Jogo, eventos), a Onda 1 libera o núcleo em paralelo e as ondas 2 a 4 fecham o que depende de outra funcionalidade. Uma onda só trava quem depende dela: cada task pode começar assim que as tasks da coluna "Depende de" estiverem prontas.

O caminho crítico é o marketplace: F15 (Caio) → F16 e F17 (Marina) → F18 (Davi). Por isso Caio faz F15 antes de F4 e F5, e Marina começa o domínio do chat contra um contrato combinado, sem esperar o anúncio pronto.

| Integrante | Funcionalidades | Tasks de base e integração | Observação |
| --- | --- | --- | --- |
| Caio | F1, F4, F5, F15 | T03, T07, T30 | Maior carga e duas tasks no caminho crítico (T03, T08) |
| Lavínia | F2, F3, F7 | T32 | F7 depende do catálogo completo (F1) |
| Bruno | F6, F8, F12 | T02, T31 | T02 (Usuário e papéis) desbloqueia todo mundo |
| Henrique | F9, F10, F11 | — | F11 depende do fórum (F10) |
| Davi | F13, F14, F18 | T04, T06, T29, T32 | Funcionalidades transversais; começa pela parte isolada de F14 |
| Marina | F16, F17 | T01, T05, T07, T29, T33, T34 | Menos funcionalidades, mais base e fechamento |

Sem data de entrega definida, o plano usa ondas em vez de datas.

## Caminho crítico

_(diagrama "dependências principais entre funcionalidades · 3 cadeias", disponível só no documento original)_

A cadeia de cima é a mais longa e passa por três pessoas; as outras só dependem da base e podem andar no ritmo de cada um. Dependências que não aparecem aqui (como F14) estão nas tabelas de cada onda.

## Onda 0 — Fundação e contratos

A Onda 0 entrega o que todas as funcionalidades usam; T02 e T03 são as mais urgentes porque quase tudo depende delas.

| ID | Task | Responsável | Depende de | Entrega |
| --- | --- | --- | --- | --- |
| T01 | Esqueleto do backend em camadas (domínio, aplicação, infraestrutura, apresentação) e do frontend Angular | Marina | — | Projeto rodando, padrão de pastas e de branches combinado |
| T02 | Usuário, autenticação e papéis (Comum, Desenvolvedor, Moderador, Admin) | Bruno | T01 | Login funcionando e checagem de papel e de dono reutilizável |
| T03 | Núcleo do catálogo: Jogo, Desenvolvedora e Gênero com JPA e uma carga inicial de jogos | Caio | T01 | Entidades e repositórios que as outras funcionalidades referenciam |
| T04 | Barramento de eventos (Observer): EventoPlataforma publicado na mesma transação da ação | Davi | T01 | Publicador e assinantes que F13, F14 e F17 vão usar |
| T05 | Base de BDD com Cucumber e convenção de cenários e steps | Marina | T01 | Um cenário de exemplo rodando no build |
| T06 | Modelo CML no Context Mapper e linguagem onipresente atualizada com as 18 funcionalidades | Davi (revisão de todos) | — | Contextos delimitados: Catálogo, Avaliações e Coleções, Perfil, Journal, Comunidade, Marketplace, Estatísticas |
| T07 | Contrato do anúncio: status, campos e eventos de mudança de status | Caio, Marina e Davi | T03 | Interface fechada para F16, F17, F14 e F18 trabalharem em paralelo |

## Onda 1 — Núcleo

Na Onda 1 os seis integrantes trabalham em paralelo; só precisam de Usuário (T02), Jogo (T03) e, no marketplace, do contrato do anúncio (T07).

| ID | Task | Responsável | Depende de | Observação |
| --- | --- | --- | --- | --- |
| T08 | F15 — Anúncios do marketplace (anunciar, editar, pausar, excluir) | Caio | T02, T03, T07 | Caminho crítico: fazer antes de T09 |
| T09 | F1 — Catálogo completo: importação via API externa, cadastro manual, perfil da desenvolvedora, consultas | Caio | T02, T03 | A exclusão lógica com vínculos (RN 3) fecha em T30 |
| T10 | F2 — Reviews e notas por categoria | Lavínia | T02, T03 | Publicar o evento de review criada, editada e excluída (T04) |
| T11 | F3 — Listas personalizadas e seus itens | Lavínia | T02, T03 | — |
| T12 | F8 — Registros de "zerado" e contagem de conclusões | Bruno | T02, T03 | Publicar o evento de conclusão (T04) |
| T13 | F12 — Journal individual (entradas, anexos, spoiler) | Bruno | T02, T03 | Prever o campo tipo\_origem usado por F13 |
| T14 | F10 — Fórum: tópicos e respostas | Henrique | T02 | Vínculo com jogo é opcional, então não espera T03 |
| T15 | F16 parte 1 — Domínio e persistência de conversa, mensagem e proposta | Marina | T02, T07 | Usa o contrato do anúncio com dados fictícios até T08 ficar pronta |
| T16 | F14 parte 1 — EstatisticaJogo: cálculos, arredondamento em 2 casas e mínimo de 3 avaliações | Davi | T03 | Testes unitários sem depender das outras funcionalidades |

## Onda 2 — Funcionalidades dependentes

A Onda 2 junta o que depende de uma funcionalidade da Onda 1 e o que ficou para depois por carga de trabalho (F4, F5, F6, F9).

| ID | Task | Responsável | Depende de | Observação |
| --- | --- | --- | --- | --- |
| T17 | F16 parte 2 — Chat ligado aos anúncios reais, aceite da proposta e telas | Marina | T08, T15 | Aceite muda o anúncio para Em Negociação |
| T18 | F17 parte 1 — Domínio do pedido, formas de pagamento (Strategy) e custódia | Marina | T15 | Pedido nasce de uma proposta Aceita |
| T19 | F4 — Wishlist com prioridade | Caio | T02, T03 | Publicar evento para F14 (presença em wishlists) |
| T20 | F5 — Currently Playing | Caio | T02, T03 | — |
| T21 | F6 — Favoritos e perfil público | Bruno | T02, T03 | O perfil completo fecha em T31 |
| T22 | F7 — Similares e feedback de relevância | Lavínia | T09 | Precisa de gêneros, tags e estúdios do catálogo real |
| T23 | F11 — Central de moderação e denúncias | Henrique | T14 | Usa os papéis Moderador e Admin de T02 |
| T24 | F9 — Lançamentos futuros e alertas | Henrique | T02, T03 | Precisa de um agendador para status e notificações de 24 h antes |
| T25 | F13 — Automação de eventos no journal | Davi | T04, T10, T12, T13 | Começa com review e zerado; compra entra em T29 |

## Onda 3 — Fechamento do marketplace e estatísticas

A Onda 3 completa o fluxo de compra de ponta a ponta e liga as estatísticas aos eventos reais.

| ID | Task | Responsável | Depende de | Observação |
| --- | --- | --- | --- | --- |
| T26 | F17 parte 2 — Checkout completo, código de rastreio, confirmação de recebimento e prazos automáticos (3 dias úteis, 7 dias) | Marina | T08, T17, T18 | Conclusão muda o anúncio para Vendido |
| T27 | F14 parte 2 — Recálculo das estatísticas por eventos | Davi | T04, T08, T10, T12, T16, T19 | Inclui o volume de negociações quando T26 estiver pronta |
| T28 | F18 — Reputação de compradores e vendedores | Davi | T26 | Só avalia pedido Concluído |
| T29 | Compra concluída gera entrada automática no journal (F17 RN 3 com F13) | Marina e Davi | T25, T26 | Marina publica o evento, Davi trata no journal |

## Onda 4 — Integração e entrega

A Onda 4 fecha as regras que cruzam funcionalidades e prepara a entrega.

| ID | Task | Responsável | Depende de | Observação |
| --- | --- | --- | --- | --- |
| T30 | Exclusão lógica do catálogo checando reviews, listas e journal (F1 RN 3) | Caio | T09, T10, T11, T13 | — |
| T31 | Perfil público completo: favoritos, currently playing e journal com spoiler mascarado | Bruno | T13, T20, T21 | — |
| T32 | Página do jogo com estatísticas e similares filtrados por avaliação da comunidade | Lavínia e Davi | T22, T27 | — |
| T33 | Conferência dos padrões de projeto (mínimo 4) e registro no README | Marina | Todas as funcionalidades | Ver a seção de padrões abaixo |
| T34 | Suíte Cucumber completa passando e revisão de CML e protótipo contra o que foi implementado | Marina (com todos) | Todas as funcionalidades | — |
| T35 | Declaração de uso de IA e entrega no GitHub com acesso para @profsauloaraujo | Todos | T33, T34 | — |

## Definição de pronto

Uma task de funcionalidade só é marcada como pronta quando cumpre os seis itens abaixo, nesta ordem sugerida:

1. Cenários BDD escritos para as 3 RNs e para a consulta
2. Entidades e regras de negócio na camada de domínio, sem depender de Spring ou JPA
3. Persistência com JPA na camada de infraestrutura
4. Serviço de aplicação e API REST, com checagem de papel e de dono quando a RN pede
5. Telas em Angular seguindo o protótipo do Figma
6. Steps do Cucumber automatizados e passando no build

## Padrões de projeto

O projeto precisa de pelo menos 4 padrões; estes encaixam naturalmente nas RNs, e cada dono confirma o seu em T33.

| Padrão | Onde | Responsável | Por quê |
| --- | --- | --- | --- |
| Observer | Barramento de eventos (T04), F13 e F14 | Davi | Review, zerado e compra disparam journal e estatísticas |
| Strategy | Formas de pagamento em F17 | Marina | Cartão simulado, PIX e saldo têm o mesmo contrato |
| Template Method | Entrada de jogos em F1 | Caio | Importação por API e cadastro manual seguem o mesmo esqueleto com passos diferentes |
| Proxy | Acesso à central de moderação em F11 | Henrique | Checa o papel antes de chegar ao serviço real |
| Decorator | Mascaramento de spoiler em F12 | Bruno | Envolve a entrada do journal sem mudar a entidade |
| Strategy (opcional) | Cálculo de similaridade em F7 | Lavínia | Critérios por gênero, tag e estúdio intercambiáveis |

## Pontos de atenção

O documento de funcionalidades tem algumas inconsistências que valem ser resolvidas antes da Onda 1:

- [ ] F17 RN 3 diz que a compra é registrada no journal pela Funcionalidade 16, mas quem faz isso é a F13 (Davi)
- [ ] F17 oferece "Saldo da Carteira", mas nenhuma funcionalidade cria a carteira; e fala em atualizar estoque, que F15 não tem
- [ ] F13 cita "metas alcançadas", mas nenhuma funcionalidade define metas
- [ ] F15 RN 3 tem "taxa de publicação" no título, mas a descrição não define taxa nenhuma
- [ ] F5 RN 2 se chama "atualização automática", mas a descrição pede que o usuário remova ou substitua manualmente
- [ ] F7 RN 2 fala em "taxa de rejeição", mas o limite é uma contagem (15 negativos); definir qual dos dois vale
- [ ] Caio tem 4 funcionalidades e duas tasks no caminho crítico; se atrasar, F4 ou F5 podem ir para quem terminar a Onda 1 antes
