## Why

Atualmente não existe um sistema para registrar e acompanhar o desempenho dos jogadores nos jogos de futebol de sábado. Com 30 jogadores divididos em 2 times toda semana, o controle de pontuação e a definição dos campeões ao final de um campeonato é feita manualmente, sem histórico. Um sistema digital automatiza esse processo e torna o ranking transparente para todos. Para garantir a integridade dos dados, apenas um usuário administrador poderá cadastrar jogadores, registrar partidas e gerenciar o campeonato — os demais apenas visualizam o ranking.

## What Changes

- Criação de um sistema web completo para gerenciar o ranking de futebol dos sábados
- Tela de login com autenticação do usuário administrador
- Tela de cadastro de jogadores (nome, posição principal e segunda posição opcional: goleiro, fixo, ala, meio campo, atacante) — restrita ao admin
- Tela de configuração do campeonato (data de início e fim) — restrita ao admin
- Tela de registro de partidas (definição dos times, resultado e data da partida) — restrita ao admin
- Cálculo automático de pontos (vitória = 3 pontos para cada jogador do time vencedor; empate = 1 ponto para cada jogador dos 2 times)
- Tela de ranking pública (qualquer pessoa pode visualizar sem login)
- Destaque dos 3 primeiros colocados com medalha ao final do campeonato
- Tela de montagem automática de times respeitando posições, com ajuste manual

## Capabilities

### New Capabilities

- `admin-auth`: Login e autenticação do usuário administrador com Spring Security; proteção das rotas de escrita; logout
- `player-management`: Cadastro e listagem de jogadores com nome e posição (escrita restrita ao admin)
- `championship-management`: Criação e configuração do campeonato com data de início e fim (restrita ao admin)
- `match-registration`: Registro de partidas exclusivamente via tela "Montar Times" (times + data); resultado definido depois na tela de partidas (PENDENTE → edição posterior); visualização, edição de resultado e exclusão de partidas (restrita ao admin)
- `ranking-view`: Visualização pública do ranking dos jogadores por pontos com destaque para os 3 primeiros (medalha de ouro, prata e bronze); colunas de vitórias, empates e derrotas
- `team-formation`: Montagem automática de times respeitando posições (formação ideal: 1 GK, 1 fixo, 2 alas, 2 meios, 1 atacante por time), com seleção de jogadores disponíveis, ajuste manual pós-sorteio e botão para registrar partida diretamente (restrita ao admin)

### Modified Capabilities

## Out of Scope

- Nenhum tipo de teste será criado: sem testes unitários, de integração, end-to-end ou qualquer outra forma de teste automatizado

## Impact

- Projeto novo: aplicação Spring Boot com Thymeleaf e banco H2 em memória
- Adição de Spring Security para autenticação e autorização
- Credenciais do admin configuradas em `application.properties` (usuário e senha fixos)
- Stack: Java + Spring Boot + Spring Data JPA + Spring Security + Thymeleaf + H2
