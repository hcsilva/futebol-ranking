### Requirement: Acesso restrito ao administrador
O sistema SHALL exigir que o usuário esteja autenticado como administrador para acessar a tela de montagem de times.

#### Scenario: Acesso não autenticado
- **WHEN** um usuário não autenticado tenta acessar `/montar-times`
- **THEN** o sistema SHALL redirecionar para a tela de login

### Requirement: Seleção de jogadores disponíveis
O sistema SHALL exibir todos os jogadores cadastrados com checkboxes para que o admin selecione quais estão disponíveis para o sorteio.

#### Scenario: Todos selecionados por padrão
- **WHEN** o admin acessa a tela de montagem de times
- **THEN** todos os jogadores SHALL aparecer marcados por padrão, com a posição exibida ao lado do nome

#### Scenario: Atalhos de seleção
- **WHEN** o admin clica em "Selecionar todos" ou "Desmarcar todos"
- **THEN** todos os checkboxes SHALL ser marcados ou desmarcados respectivamente

#### Scenario: Contador de selecionados
- **WHEN** o admin marca ou desmarca jogadores
- **THEN** o sistema SHALL exibir em tempo real quantos jogadores estão selecionados

### Requirement: Montagem automática de times respeitando posições
O sistema SHALL distribuir os jogadores selecionados em dois times seguindo a formação ideal (1 Goleiro, 1 Fixo, 2 Alas, 2 Meio Campo, 1 Atacante por time). Jogadores sem posição ou excedentes são distribuídos aleatoriamente para equilibrar o tamanho dos times.

#### Scenario: Sorteio com jogadores suficientes para formação completa
- **WHEN** o admin seleciona jogadores que cobrem todos os postos da formação ideal (pelo menos 2 goleiros, 2 fixos, 4 alas, 4 meios, 2 atacantes)
- **THEN** o sistema SHALL montar os dois times com a formação exata, distribuindo aleatoriamente dentro de cada posição

#### Scenario: Sorteio com posições faltando
- **WHEN** não há jogadores suficientes para preencher alguma posição da formação
- **THEN** o sistema SHALL preencher as vagas faltantes de forma aleatória com os jogadores restantes

#### Scenario: Goleiros nunca no mesmo time
- **WHEN** há ao menos 2 goleiros selecionados
- **THEN** o sistema SHALL garantir que cada time receba no máximo 1 goleiro
- **AND** jogadores com posição Goleiro excedentes (3º, 4º...) só são alocados em times que ainda não possuem goleiro; se ambos os times já têm goleiro, o excedente é tratado como jogador de linha

#### Scenario: Equilíbrio de tamanho
- **WHEN** o número de jogadores selecionados é ímpar
- **THEN** a diferença de jogadores entre os dois times SHALL ser de no máximo 1

### Requirement: Novo sorteio com mesma seleção
O sistema SHALL permitir realizar um novo sorteio mantendo os mesmos jogadores selecionados.

#### Scenario: Refazer sorteio
- **WHEN** o admin clica em "Novo Sorteio"
- **THEN** o sistema SHALL gerar uma nova distribuição aleatória para os mesmos jogadores marcados, sem precisar rolar a página

### Requirement: Ajuste manual dos times
O sistema SHALL permitir mover jogadores entre os times individualmente, sem recarregar a página.

#### Scenario: Mover jogador do Time A para o Time B
- **WHEN** o admin clica no botão "→" ao lado de um jogador no Time A
- **THEN** o jogador SHALL ser movido imediatamente para o Time B e o contador de cada time SHALL ser atualizado

#### Scenario: Mover jogador do Time B para o Time A
- **WHEN** o admin clica no botão "←" ao lado de um jogador no Time B
- **THEN** o jogador SHALL ser movido imediatamente para o Time A e o contador de cada time SHALL ser atualizado

### Requirement: Registro de partida a partir dos times montados
O sistema SHALL permitir registrar uma partida diretamente a partir dos times montados na tela de montagem.

#### Scenario: Registrar partida com times definidos
- **WHEN** o admin clica em "Registrar Partida", informa a data e confirma
- **THEN** a partida é salva com Time A, Time B, data informada e resultado PENDENTE

#### Scenario: Registro sem campeonato ativo
- **WHEN** o admin tenta registrar uma partida sem campeonato ativo
- **THEN** o sistema SHALL bloquear o registro e exibir mensagem de erro
