## ADDED Requirements

### Requirement: Acesso público ao ranking
O sistema SHALL permitir que qualquer pessoa visualize o ranking sem necessidade de autenticação.

#### Scenario: Acesso ao ranking sem login
- **WHEN** qualquer pessoa acessa `/ranking`
- **THEN** o sistema SHALL exibir o ranking sem solicitar login

#### Scenario: Navbar exibe link de login para não autenticados
- **WHEN** um usuário não autenticado visualiza o ranking
- **THEN** a navbar SHALL exibir um link "Entrar" levando à tela de login

#### Scenario: Navbar exibe opções de admin para autenticados
- **WHEN** o administrador está autenticado e visualiza o ranking
- **THEN** a navbar SHALL exibir links para Jogadores, Campeonato, Partidas e um botão de Logout

### Requirement: Exibição do ranking do campeonato
O sistema SHALL exibir o ranking dos jogadores do campeonato ativo ordenado por pontos totais de forma decrescente.

#### Scenario: Ranking com jogadores pontuados
- **WHEN** o usuário acessa a tela de ranking com partidas registradas
- **THEN** o sistema SHALL exibir todos os jogadores que participaram de ao menos uma partida, ordenados por pontos (maior para menor)

#### Scenario: Empate de pontos no ranking
- **WHEN** dois ou mais jogadores possuem o mesmo total de pontos
- **THEN** o sistema SHALL desempatá-los pelo número de vitórias (partidas em que o jogador estava no time vencedor), em ordem decrescente

#### Scenario: Ranking vazio
- **WHEN** nenhuma partida foi registrada no campeonato
- **THEN** o sistema SHALL exibir mensagem indicando que ainda não há partidas registradas

### Requirement: Destaque dos 3 primeiros com medalha
O sistema SHALL destacar visualmente os 3 primeiros colocados do ranking com medalhas: 1º lugar (ouro), 2º lugar (prata), 3º lugar (bronze).

#### Scenario: Campeonato com ao menos 3 jogadores pontuados
- **WHEN** o ranking é exibido e há ao menos 3 jogadores com pontos
- **THEN** o 1º colocado SHALL ser marcado com medalha de ouro, o 2º com prata e o 3º com bronze

#### Scenario: Campeonato encerrado
- **WHEN** o campeonato é encerrado e o ranking final é exibido
- **THEN** os 3 primeiros colocados SHALL aparecer com destaque visual de campeões (medalhas e posição em evidência)

#### Scenario: Menos de 3 jogadores pontuados
- **WHEN** há menos de 3 jogadores com pontos no ranking
- **THEN** o sistema SHALL aplicar medalhas apenas para as posições existentes (ex: somente ouro e prata se houver 2 jogadores)

### Requirement: Estatísticas completas no ranking
O sistema SHALL exibir, para cada jogador no ranking, pontos, vitórias, empates e derrotas. Partidas com resultado PENDENTE não são contabilizadas em nenhuma estatística.

#### Scenario: Visualização de estatísticas
- **WHEN** o usuário visualiza o ranking
- **THEN** cada linha SHALL mostrar: posição, nome do jogador, pontos totais, vitórias, empates e derrotas

#### Scenario: Partidas pendentes não afetam estatísticas
- **WHEN** há partidas registradas com resultado PENDENTE
- **THEN** essas partidas SHALL ser ignoradas no cálculo de pontos, vitórias, empates e derrotas
