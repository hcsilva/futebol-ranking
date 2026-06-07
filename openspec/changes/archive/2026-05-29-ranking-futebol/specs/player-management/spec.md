## ADDED Requirements

### Requirement: Acesso restrito ao administrador
O sistema SHALL exigir que o usuário esteja autenticado como administrador para acessar qualquer operação de escrita de jogadores.

#### Scenario: Acesso não autenticado à tela de jogadores
- **WHEN** um usuário não autenticado tenta acessar a tela de gerenciamento de jogadores
- **THEN** o sistema SHALL redirecionar para a tela de login

#### Scenario: Admin autenticado acessa tela de jogadores
- **WHEN** o administrador está autenticado e acessa a tela de jogadores
- **THEN** o sistema SHALL exibir o formulário de cadastro e a lista de jogadores normalmente

### Requirement: Cadastro de jogador
O sistema SHALL permitir o cadastro de um jogador informando o nome e, opcionalmente, até duas posições que ele joga.

As posições disponíveis são: Goleiro, Fixo, Ala, Meio Campo, Atacante. Ambas as posições são opcionais — um jogador pode ser cadastrado sem posição definida. A segunda posição não pode ser igual à primeira.

#### Scenario: Cadastro com sucesso (sem posição)
- **WHEN** o usuário preenche apenas o nome do jogador e confirma
- **THEN** o jogador é salvo no banco sem posição e aparece na lista de jogadores

#### Scenario: Cadastro com sucesso (com uma posição)
- **WHEN** o usuário preenche o nome e seleciona apenas a primeira posição e confirma
- **THEN** o jogador é salvo com a posição informada e a posição é exibida como badge ao lado do nome na lista

#### Scenario: Cadastro com sucesso (com duas posições)
- **WHEN** o usuário preenche o nome, seleciona a primeira e a segunda posição (distintas) e confirma
- **THEN** o jogador é salvo com ambas as posições e dois badges são exibidos ao lado do nome na lista

#### Scenario: Segunda posição igual à primeira
- **WHEN** o usuário seleciona a mesma posição nos dois selects
- **THEN** o sistema SHALL bloquear o cadastro e exibir mensagem de validação

#### Scenario: Nome duplicado
- **WHEN** o usuário tenta cadastrar um jogador com nome já existente
- **THEN** o sistema SHALL exibir uma mensagem de erro informando que o nome já está em uso

#### Scenario: Nome vazio
- **WHEN** o usuário tenta submeter o formulário com o campo nome vazio
- **THEN** o sistema SHALL rejeitar o cadastro e exibir mensagem de validação

### Requirement: Listagem de jogadores
O sistema SHALL exibir todos os jogadores cadastrados em uma lista, incluindo as posições de cada um quando disponíveis.

#### Scenario: Listagem com jogadores
- **WHEN** o usuário acessa a tela de jogadores
- **THEN** o sistema SHALL exibir todos os jogadores cadastrados em ordem alfabética, com badge(s) de posição ao lado do nome (um badge por posição informada)

#### Scenario: Listagem vazia
- **WHEN** nenhum jogador foi cadastrado ainda
- **THEN** o sistema SHALL exibir uma mensagem indicando que não há jogadores cadastrados

### Requirement: Remoção de jogador
O sistema SHALL permitir a remoção de um jogador que não possui partidas registradas.

#### Scenario: Remoção bem-sucedida
- **WHEN** o usuário remove um jogador sem partidas associadas
- **THEN** o jogador é removido da lista

#### Scenario: Tentativa de remover jogador com partidas
- **WHEN** o usuário tenta remover um jogador que já participou de partidas
- **THEN** o sistema SHALL bloquear a remoção e exibir mensagem explicando o motivo
