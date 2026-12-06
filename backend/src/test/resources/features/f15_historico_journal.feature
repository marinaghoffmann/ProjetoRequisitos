# language: pt
Funcionalidade: Histórico textual privado do Journal manual
  Como dono de uma anotação, quero consultar e restaurar versões anteriores
  sem perder as revisões intermediárias nem recuperar imagens apagadas.

  Contexto:
    Dado o jogador "bruno histórico" autenticado

  Cenário: Criação e edição preservam snapshots imutáveis
    Dado uma anotação versionada com jogo, tags e spoiler
    Quando todos os campos textuais da anotação são alterados
    Então o histórico possui 2 versões e a primeira está intacta

  Cenário: Restauração gera outra versão e reaplica o mascaramento de spoiler
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    Quando o dono restaura a versão 1 da anotação
    Então o histórico possui 3 versões e a primeira está intacta
    E a versão atual recupera os campos originais sem apagar a segunda versão

  Esquema do Cenário: Outra conta não acessa nem restaura o histórico privado
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    Quando outra conta tenta "<ação>" o histórico da anotação
    Então a operação deve ser recusada com a mensagem "Apenas o dono pode alterar esta entrada"

    Exemplos:
      | ação      |
      | consultar |
      | restaurar |

  Cenário: Alterar só imagens não cria revisão textual
    Dado uma anotação versionada com jogo, tags e spoiler
    Quando o dono troca as imagens da anotação e mantém o conteúdo textual
    Então o histórico possui 1 versões e a primeira está intacta

  Cenário: Restaurar conteúdo antigo preserva os anexos atuais
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    E o dono troca as imagens da anotação e mantém o conteúdo textual
    Quando o dono restaura a versão 1 da anotação
    Então a restauração conserva somente as imagens atuais

  Cenário: Restaurar exige que o jogo continue na biblioteca
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    E o jogo da versão original sai da biblioteca do dono
    Quando o dono restaura a versão 1 da anotação
    Então a operação deve ser recusada com a mensagem "Adicione o jogo à sua biblioteca para registrar uma entrada no Journal"
    E a segunda versão permanece atual e não há nova revisão

  Cenário: Restaurar versão com o mesmo jogo não exige que ele continue na biblioteca
    Dado uma anotação versionada com jogo, tags e spoiler
    E o dono altera só o texto da anotação, mantendo o jogo
    E o jogo da versão original sai da biblioteca do dono
    Quando o dono restaura a versão 1 da anotação
    Então o histórico possui 3 versões e a primeira está intacta

  Cenário: Falha transacional desfaz restauração e nova revisão juntas
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    Quando a transação falha depois de restaurar a anotação
    Então a segunda versão permanece atual e não há nova revisão

  Cenário: Excluir anotação remove também as revisões e suas tags
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    Quando o dono exclui a anotação versionada
    Então as revisões e suas tags são excluídas junto com a anotação

  Cenário: Anotação antiga preserva seu estado anterior na primeira edição
    Dado uma anotação anterior à implantação do histórico
    Quando todos os campos textuais da anotação são alterados
    Então o histórico possui 2 versões e a primeira está intacta

  Cenário: Histórico paginado mostra as revisões mais recentes primeiro
    Dado uma anotação versionada com jogo, tags e spoiler
    Quando o dono produz mais 20 revisões textuais
    Então o histórico tem páginas sem repetir ou perder revisões

  Cenário: Entradas automáticas não participam do histórico manual
    Dado uma entrada automática sem histórico manual
    Quando o dono consulta o histórico manual dessa entrada
    Então a operação deve ser recusada com a mensagem "Entradas automáticas não podem ser editadas"

  Cenário: Não restaurar a própria versão atual
    Dado uma anotação versionada com jogo, tags e spoiler
    Quando o dono restaura a versão 1 da anotação
    Então a operação deve ser recusada com a mensagem "Esta revisão já é a versão atual"

  Cenário: Revisão inexistente não modifica a anotação
    Dado uma anotação versionada com jogo, tags e spoiler
    E todos os campos textuais da anotação são alterados
    Quando o dono restaura a versão 99 da anotação
    Então a operação deve ser recusada com a mensagem "Revisão não encontrada"
    E a segunda versão permanece atual e não há nova revisão
