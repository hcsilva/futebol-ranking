## 1. Configuração do Projeto

- [x] 1.1 Criar projeto Spring Boot com dependências: Spring Web, Spring Data JPA, Thymeleaf, H2, Spring Security
- [x] 1.2 Configurar `application.properties`: H2 file, datasource, JPA DDL auto, console H2, credenciais do admin (`app.admin.username`, `app.admin.password` com hash BCrypt)
- [x] 1.3 Criar estrutura de pacotes: `model`, `repository`, `service`, `controller`, `config`

## 2. Autenticação e Segurança

- [x] 2.1 Adicionar dependência `thymeleaf-extras-springsecurity6` (ou versão compatível) ao `pom.xml`/`build.gradle`
- [x] 2.2 Criar classe `SecurityConfig` configurando: tela de login em `/login`, logout em `/logout`, rotas públicas (`/`, `/ranking`) e rotas protegidas (`/jogadores/**`, `/campeonato/**`, `/partidas/**`)
- [x] 2.3 Criar `AdminUserConfig` que carrega usuário e senha do `application.properties` e registra `InMemoryUserDetailsManager` com `PasswordEncoder` BCrypt
- [x] 2.4 Criar template Thymeleaf `auth/login.html` com formulário de login (campos usuário e senha, botão entrar) e mensagem de erro para credenciais inválidas

## 3. Modelo de Dados

- [x] 3.1 Criar entidade `Jogador` (id, nome)
- [x] 3.2 Criar entidade `Campeonato` (id, dataInicio, dataFim, status: ATIVO/ENCERRADO)
- [x] 3.3 Criar entidade `Partida` (id, campeonato, dataPartida, resultado: VITORIA_A/VITORIA_B/EMPATE)
- [x] 3.4 Criar entidade `PartidaJogador` (id, partida, jogador, time: A/B, pontosGanhos)
- [x] 3.5 Criar repositories JPA para todas as entidades

## 4. Gerenciamento de Jogadores

- [x] 4.1 Criar `JogadorService` com métodos: listar, salvar (com validação de nome duplicado), remover (com verificação de partidas)
- [x] 4.2 Criar `JogadorController` com rotas GET `/jogadores`, POST `/jogadores/novo` e POST `/jogadores/{id}/remover`
- [x] 4.3 Criar template Thymeleaf `jogadores/lista.html` com formulário de cadastro e lista de jogadores em ordem alfabética

## 5. Gerenciamento de Campeonato

- [x] 5.1 Criar `CampeonatoService` com métodos: buscarAtivo, criar (com validação de campeonato já ativo e datas), encerrar
- [x] 5.2 Criar `CampeonatoController` com rotas GET `/campeonato`, POST `/campeonato/novo`, POST `/campeonato/encerrar`
- [x] 5.3 Criar template Thymeleaf `campeonato/index.html` com exibição do campeonato ativo (datas, status, número de partidas) e formulário de criação quando não há campeonato ativo

## 6. Registro de Partidas

- [x] 6.1 Criar `PartidaService` com métodos: listar por campeonato, registrar (com cálculo de pontos: vitória=3, empate=1, derrota=0), validações
- [x] 6.2 Criar `PartidaController` com rotas GET `/partidas`, GET `/partidas/nova`, POST `/partidas/nova`
- [x] 6.3 Criar template Thymeleaf `partidas/nova.html` com dois grupos de checkboxes (Time A / Time B) para seleção de jogadores e seleção do resultado
- [x] 6.4 Criar template Thymeleaf `partidas/lista.html` com histórico de partidas do campeonato em ordem cronológica decrescente
- [x] 6.5 Adicionar validação no service: jogador não pode estar em ambos os times na mesma partida

## 7. Ranking

- [x] 7.1 Criar query JPQL/nativa em `PartidaJogadorRepository` que agrega pontos totais e número de vitórias por jogador para um campeonato
- [x] 7.2 Criar `RankingService` com método: calcularRanking(campeonato) retornando lista ordenada por pontos DESC, vitórias DESC (critério de desempate)
- [x] 7.3 Criar `RankingController` com rota GET `/ranking` (pública, sem autenticação)
- [x] 7.4 Criar template Thymeleaf `ranking/index.html` com tabela de ranking mostrando posição, nome, pontos e vitórias
- [x] 7.5 Adicionar destaque visual no template para os 3 primeiros: ícone/badge de medalha de ouro (1º), prata (2º) e bronze (3º) usando Bootstrap badges ou emojis

## 8. Navegação e Ajustes Finais

- [x] 8.1 Criar template `layout/base.html` com navbar Thymeleaf: link Ranking (sempre visível), links Jogadores/Campeonato/Partidas (somente para admin via `sec:authorize="isAuthenticated()"`), botão Logout (autenticado) e link Entrar (não autenticado)
- [x] 8.2 Adicionar Bootstrap via CDN no layout base
- [x] 8.3 Criar página inicial `/` redirecionando para `/ranking`

## 9. Posição do Jogador

- [x] 9.1 Criar enum `PosicaoJogador` com valores: GOLEIRO, FIXO, ALA, MEIO_CAMPO, ATACANTE (cada um com label em português)
- [x] 9.2 Adicionar campo `posicao` (nullable, `@Enumerated(EnumType.STRING)`) na entidade `Jogador`
- [x] 9.3 Atualizar `JogadorService.salvar()` para receber e persistir a posição
- [x] 9.4 Atualizar `JogadorController` para receber `posicao` no POST e passar `PosicaoJogador.values()` para a view
- [x] 9.5 Atualizar template `jogadores/lista.html`: adicionar select de posição no formulário de cadastro e exibir badge de posição na lista

## 10. Data da Partida

- [x] 10.1 Adicionar campo `dataPartida: LocalDate` com `@DateTimeFormat(iso = ISO.DATE)` no `RegistrarPartidaForm`
- [x] 10.2 Atualizar `PartidaService.registrar()` para usar a data do formulário (fallback: `LocalDate.now()`)
- [x] 10.3 Adicionar input `type="date"` no template `partidas/nova.html` com valor padrão = data atual

## 11. Montagem Automática de Times

- [x] 11.1 Criar `MontarTimesService` com algoritmo de distribuição por posição (1 GK, 1 fixo, 2 alas, 2 meios, 1 atacante por time), overflow aleatório para equilibrar times, e regra de goleiro único por time
- [x] 11.2 Criar `MontarTimesController` com GET `/montar-times` (formulário) e POST `/montar-times` (executa sorteio)
- [x] 11.3 Criar template `times/montar.html` com seleção de jogadores em `column-count` CSS (nomes em coluna única por grupo, posições entre parênteses), contadores e botão "Novo Sorteio"
- [x] 11.4 Implementar ajuste manual via JavaScript: botão `→`/`←` em cada jogador move entre times sem recarregar página
- [x] 11.5 Adicionar link "Montar Times" na navbar (autenticados)
- [x] 11.6 Adicionar botão "Registrar Partida" nos times gerados: abre modal com campo de data (padrão = hoje); submete POST para `/partidas/nova` via form dinâmico com token CSRF; resultado não é coletado (fica PENDENTE)

## 12. Segunda Posição do Jogador

- [x] 12.1 Adicionar campo `posicao2` (nullable, `@Enumerated(EnumType.STRING)`) na entidade `Jogador`
- [x] 12.2 Adicionar método `getPosicaoDisplay()` em `Jogador` retornando `"(Pos1)"`, `"(Pos1, Pos2)"` ou `""`
- [x] 12.3 Atualizar `JogadorService.salvar()` para receber `posicao2` e validar que `posicao != posicao2`
- [x] 12.4 Atualizar `JogadorController` para receber `posicao2` no POST
- [x] 12.5 Atualizar `jogadores/lista.html`: adicionar segundo select "Posição 2 (opcional)" com validação JS em tempo real; exibir dois badges na lista quando ambas estão definidas
- [x] 12.6 Atualizar `times/montar.html`: exibir posições entre parênteses via `getPosicaoDisplay()` na lista de seleção e nos cards dos times

## 13. Fluxo de Partidas Reformulado

- [x] 13.1 Adicionar `ResultadoPartida.PENDENTE`; pontos para PENDENTE = 0
- [x] 13.2 Criar `PartidaDetalheDto` (record com `Partida`, `timeA`, `timeB`)
- [x] 13.3 Adicionar `PartidaService.listarDetalhadoPorCampeonato()` carregando jogadores de cada time
- [x] 13.4 Adicionar `PartidaService.editarResultado()` recalculando `pontosGanhos` de todos os `PartidaJogador` da partida
- [x] 13.5 Adicionar `PartidaService.excluir()` removendo `PartidaJogador` e `Partida`
- [x] 13.6 Remover GET `/partidas/nova`; manter POST `/partidas/nova` (destino do form de Montar Times)
- [x] 13.7 Adicionar `POST /partidas/{id}/resultado` e `POST /partidas/{id}/excluir` no `PartidaController`
- [x] 13.8 Reescrever `partidas/lista.html`: cards com Time A vs Time B, badge de resultado (incluindo Pendente), botão "Editar resultado" (modal com 3 opções via `data-*` attributes) e botão excluir com confirmação
- [x] 13.9 Remover botão "Registrar Partida" da tela de campeonato (`campeonato/index.html`)

## 14. Estatísticas Completas no Ranking

- [x] 14.1 Adicionar campos `empates` e `derrotas` em `RankingItemDto`
- [x] 14.2 Atualizar `RankingService.calcularRanking()`: ignorar partidas PENDENTE; contabilizar empates (1 pt) e derrotas (0 pt) separadamente
- [x] 14.3 Adicionar colunas "Empates" e "Derrotas" na tabela `ranking/index.html`
