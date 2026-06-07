## ADDED Requirements

### Requirement: Acesso restrito ao administrador
O sistema SHALL exigir que o usuário esteja autenticado como administrador para criar, encerrar ou visualizar a tela de gerenciamento do campeonato.

#### Scenario: Acesso não autenticado à tela de campeonato
- **WHEN** um usuário não autenticado tenta acessar a tela de campeonato
- **THEN** o sistema SHALL redirecionar para a tela de login

#### Scenario: Admin autenticado acessa tela de campeonato
- **WHEN** o administrador está autenticado e acessa `/campeonato`
- **THEN** o sistema SHALL exibir as informações do campeonato ativo ou o formulário de criação

### Requirement: Criação de campeonato
O sistema SHALL permitir criar um campeonato informando a data de início e a data de fim.

#### Scenario: Criação com sucesso
- **WHEN** o usuário informa datas válidas (início antes do fim) e confirma
- **THEN** o campeonato é criado com status "ativo"

#### Scenario: Data de fim antes da data de início
- **WHEN** o usuário informa uma data de fim anterior à data de início
- **THEN** o sistema SHALL rejeitar a criação e exibir mensagem de validação

#### Scenario: Criação com campeonato já ativo
- **WHEN** já existe um campeonato ativo e o usuário tenta criar outro
- **THEN** o sistema SHALL bloquear a criação e informar que é necessário encerrar o campeonato atual primeiro

### Requirement: Encerramento de campeonato
O sistema SHALL permitir encerrar manualmente o campeonato ativo.

#### Scenario: Encerramento manual
- **WHEN** o usuário aciona o encerramento do campeonato
- **THEN** o status do campeonato muda para "encerrado" e o ranking final é exibido com as medalhas dos 3 primeiros

### Requirement: Visualização do campeonato atual
O sistema SHALL exibir as informações do campeonato ativo (nome, data de início, data de fim, número de partidas registradas).

#### Scenario: Campeonato ativo existente
- **WHEN** o usuário acessa a tela do campeonato
- **THEN** o sistema SHALL exibir as datas e o status atual

#### Scenario: Nenhum campeonato ativo
- **WHEN** não há campeonato ativo
- **THEN** o sistema SHALL exibir opção para criar um novo campeonato
