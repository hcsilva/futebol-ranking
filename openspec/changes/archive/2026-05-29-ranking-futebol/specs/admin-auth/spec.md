## ADDED Requirements

### Requirement: Login do administrador
O sistema SHALL fornecer uma tela de login onde o administrador informa usuário e senha para autenticar-se.

#### Scenario: Login com credenciais corretas
- **WHEN** o administrador informa usuário e senha corretos e confirma
- **THEN** o sistema SHALL autenticá-lo e redirecioná-lo para a página inicial autenticada

#### Scenario: Login com credenciais incorretas
- **WHEN** o administrador informa usuário ou senha incorretos
- **THEN** o sistema SHALL exibir mensagem de erro e permanecer na tela de login

#### Scenario: Acesso direto a rota protegida sem autenticação
- **WHEN** um usuário não autenticado tenta acessar qualquer rota de escrita (ex: `/jogadores`, `/campeonato`, `/partidas`, `/montar-times`)
- **THEN** o sistema SHALL redirecionar para a tela de login

### Requirement: Logout do administrador
O sistema SHALL permitir que o administrador encerre a sessão.

#### Scenario: Logout bem-sucedido
- **WHEN** o administrador aciona o logout
- **THEN** a sessão é encerrada e o sistema SHALL redirecionar para a tela de login

### Requirement: Rotas públicas (sem autenticação)
O sistema SHALL permitir acesso público à tela de ranking sem necessidade de login.

#### Scenario: Acesso ao ranking sem login
- **WHEN** qualquer pessoa acessa `/ranking`
- **THEN** o sistema SHALL exibir o ranking normalmente, sem exigir autenticação

#### Scenario: Página inicial redireciona para ranking público
- **WHEN** qualquer pessoa acessa `/`
- **THEN** o sistema SHALL exibir ou redirecionar para o ranking sem exigir login

### Requirement: Proteção de rotas de escrita
O sistema SHALL exigir autenticação como administrador para todas as operações de escrita.

#### Scenario: Rotas de jogadores protegidas
- **WHEN** um usuário não autenticado tenta acessar GET `/jogadores`, POST `/jogadores/novo` ou POST `/jogadores/{id}/remover`
- **THEN** o sistema SHALL redirecionar para a tela de login

#### Scenario: Rotas de campeonato protegidas
- **WHEN** um usuário não autenticado tenta acessar GET `/campeonato`, POST `/campeonato/novo` ou POST `/campeonato/encerrar`
- **THEN** o sistema SHALL redirecionar para a tela de login

#### Scenario: Rotas de partidas protegidas
- **WHEN** um usuário não autenticado tenta acessar GET `/partidas`, POST `/partidas/nova`, POST `/partidas/{id}/resultado` ou POST `/partidas/{id}/excluir`
- **THEN** o sistema SHALL redirecionar para a tela de login

#### Scenario: Rota de montar times protegida
- **WHEN** um usuário não autenticado tenta acessar GET `/montar-times` ou POST `/montar-times`
- **THEN** o sistema SHALL redirecionar para a tela de login
