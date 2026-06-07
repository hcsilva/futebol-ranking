## ADDED Requirements

### Requirement: Acesso restrito ao administrador
O sistema SHALL exigir que o usuário esteja autenticado como administrador para registrar ou visualizar partidas.

#### Scenario: Acesso não autenticado à tela de partidas
- **WHEN** um usuário não autenticado tenta acessar qualquer rota de partidas
- **THEN** o sistema SHALL redirecionar para a tela de login

### Requirement: Registro de partida via Montar Times
Partidas são registradas exclusivamente a partir da tela "Montar Times". O resultado não é definido no momento do registro — a partida nasce com resultado `PENDENTE`.

A data da partida é selecionada no modal de registro, com valor padrão igual à data atual.

#### Scenario: Registro bem-sucedido
- **WHEN** o admin monta os times e clica em "Registrar Partida" na tela de Montar Times, informa a data e confirma
- **THEN** a partida é salva com Time A, Time B, data e resultado PENDENTE (0 pontos para todos)

#### Scenario: Tentativa sem campeonato ativo
- **WHEN** o admin tenta registrar uma partida sem campeonato ativo
- **THEN** o sistema SHALL bloquear o registro e exibir mensagem de erro

#### Scenario: Time sem jogadores
- **WHEN** o admin tenta registrar sem ao menos 1 jogador em cada time
- **THEN** o sistema SHALL exibir alerta e impedir o registro

### Requirement: Jogador em apenas um time por partida
O sistema SHALL garantir que um mesmo jogador não possa estar nos dois times na mesma partida.

#### Scenario: Seleção duplicada
- **WHEN** o admin move um jogador para o Time B que já está no Time A (ou vice-versa)
- **THEN** esse jogador existe em apenas um dos times (a operação de mover o remove do time de origem)

### Requirement: Visualização de partidas
O sistema SHALL exibir todas as partidas do campeonato ativo em cards individuais, mostrando data, jogadores de cada time e resultado.

#### Scenario: Partida pendente
- **WHEN** o usuário acessa a tela de partidas e há partidas sem resultado
- **THEN** essas partidas SHALL exibir o badge "Pendente" em amarelo

#### Scenario: Partida com resultado
- **WHEN** o resultado foi definido
- **THEN** o badge SHALL refletir o resultado (Vitória Time A / Empate / Vitória Time B) e o time vencedor SHALL exibir um ícone de troféu

#### Scenario: Nenhuma partida registrada
- **WHEN** nenhuma partida foi registrada no campeonato
- **THEN** o sistema SHALL exibir mensagem orientando o uso da tela "Montar Times"

### Requirement: Edição de resultado
O sistema SHALL permitir ao admin definir ou alterar o resultado de qualquer partida. Ao salvar, os pontos de todos os jogadores daquela partida são recalculados automaticamente.

#### Scenario: Definir resultado de partida pendente
- **WHEN** o admin clica em "Editar resultado" em uma partida PENDENTE e seleciona Vitória A
- **THEN** o sistema atualiza o resultado, atribui 3 pontos a cada jogador do Time A e 0 ao Time B

#### Scenario: Alterar resultado já definido
- **WHEN** o admin edita uma partida que já tinha resultado e seleciona outro
- **THEN** os pontos são recalculados para o novo resultado

#### Scenario: Resultado obrigatório no modal
- **WHEN** o admin abre o modal e tenta salvar sem selecionar nenhum resultado
- **THEN** o sistema SHALL exibir mensagem de validação e não salvar

### Requirement: Exclusão de partida
O sistema SHALL permitir ao admin excluir uma partida. A exclusão remove a partida e todos os registros de pontos associados.

#### Scenario: Excluir partida com confirmação
- **WHEN** o admin clica no botão de excluir e confirma o diálogo
- **THEN** a partida e seus registros de PartidaJogador são removidos do banco

#### Scenario: Cancelar exclusão
- **WHEN** o admin clica no botão de excluir mas cancela o diálogo de confirmação
- **THEN** a partida permanece inalterada
