## Context

Aplicação web nova, sem código legado. O grupo joga futebol todo sábado, com 30 jogadores divididos em 2 times por partida. Um campeonato tem data de início e fim. Os pontos são acumulados por partida: vitória dá 3 pontos a cada jogador do time vencedor; empate dá 1 ponto a cada jogador dos 2 times. Ao fim do campeonato, os 3 jogadores com mais pontos recebem medalha (ouro, prata, bronze).

Stack escolhida: Java 17 + Spring Boot + Spring Data JPA + Spring Security + Thymeleaf + H2 (banco com arquivo para persistência local).

Modelo de acesso: apenas um usuário administrador pode realizar operações de escrita (cadastrar jogadores, criar/encerrar campeonato, registrar partidas). O ranking é público — qualquer pessoa pode acessar sem login.

## Goals / Non-Goals

**Goals:**
- Login e sessão do administrador via Spring Security
- Proteção de todas as rotas de escrita (jogadores, campeonato, partidas, montar times) — acesso exclusivo ao admin
- Ranking público acessível sem autenticação
- CRUD de jogadores com posição opcional (goleiro, fixo, ala, meio campo, atacante)
- Criação e gerenciamento de campeonato com datas
- Registro de partidas com seleção de jogadores para cada time, resultado e data da partida
- Cálculo automático de pontos e ranking
- Exibição do ranking com destaque para os 3 primeiros (medalhas)
- Montagem automática de times respeitando posições, com ajuste manual pós-sorteio

**Non-Goals:**
- Cadastro de múltiplos usuários ou gerenciamento de usuários via UI (credenciais do admin são fixas em `application.properties`)
- Múltiplos campeonatos simultâneos ativos
- Histórico de partidas por jogador (além do ranking agregado)
- Aplicativo mobile
- Persistência em banco externo (H2 em memória é suficiente para o uso)

## Decisions

### 1. H2 em memória vs. H2 com arquivo

**Decisão**: H2 com arquivo (`spring.datasource.url=jdbc:h2:file:./data/futebol`) para persistir os dados entre reinicializações da aplicação.

**Alternativa considerada**: H2 em memória — descartado porque os dados seriam perdidos a cada restart do servidor.

**Rationale**: Os dados dos campeonatos e jogadores precisam sobreviver a reinicios. H2 file mantém a simplicidade sem exigir instalação de banco externo.

---

### 2. Modelo de dados: partida com dois times

**Decisão**: Uma `Partida` tem dois conjuntos de jogadores (TimeA e TimeB) representados por uma tabela de associação `partida_jogador` com um campo `time` (A ou B) e outro `pontos_ganhos`.

**Alternativa considerada**: Duas entidades separadas (TimeA, TimeB) — descartado por complexidade desnecessária.

**Rationale**: Relacionamento N:N entre Partida e Jogador com dado extra (qual time) é o modelo mais limpo.

---

### 3. Spring Security com usuário em memória (InMemoryUserDetailsManager)

**Decisão**: Configurar Spring Security com um único usuário administrador definido em `application.properties` (propriedades `app.admin.username` e `app.admin.password`), carregado via `InMemoryUserDetailsManager`.

**Alternativa considerada**: Usuário salvo no banco H2 — descartado por ser excessivo para um único admin fixo; exigiria tela de cadastro e gerenciamento de usuário sem necessidade real.

**Alternativa considerada**: HTTP Basic Auth — descartado pois Thymeleaf com formulário de login oferece experiência melhor (tela dedicada, mensagem de erro, logout).

**Rationale**: Um único admin com credenciais fixas é o caso de uso descrito. `InMemoryUserDetailsManager` é direto, sem banco, sem complexidade desnecessária. A senha deve ser armazenada com BCrypt no properties.

---

### 4. Thymeleaf com Bootstrap simples

**Decisão**: Templates Thymeleaf com Bootstrap via CDN para estilização básica das telas.

**Rationale**: Sem necessidade de build frontend (npm/webpack). Thymeleaf + Bootstrap CDN entrega UI funcional e agradável sem complexidade adicional.

---

### 5. Apenas um campeonato ativo por vez

**Decisão**: O sistema suporta um campeonato ativo de cada vez. Um novo campeonato só pode ser criado após o atual ser encerrado.

**Rationale**: O grupo joga em ciclos (um campeonato por vez). Suporte a múltiplos campeonatos simultâneos aumentaria complexidade sem benefício real.

---

### 6. Montagem de times: algoritmo server-side com ajuste client-side

**Decisão**: O sorteio é executado no servidor (POST `/montar-times`) e o resultado é renderizado via Thymeleaf. O ajuste manual posterior é feito puramente em JavaScript (mover `<li>` entre listas), sem nova requisição ao servidor.

**Alternativa considerada**: Sorteio 100% client-side em JavaScript — descartado porque a lógica de distribuição por posição é mais clara e testável no servidor, em Java.

**Alternativa considerada**: Drag-and-drop com biblioteca JS — descartado por adicionar dependência externa sem ganho real de UX para o caso de uso (mover 1 ou 2 jogadores por sorteio).

**Rationale**: A tela de montagem de times é uma ferramenta de planejamento, não persiste nada no banco. O admin monta os times, ajusta manualmente se quiser e usa o resultado para registrar a partida depois.

---

### 7. Posição do jogador: dois campos opcionais

**Decisão**: A entidade `Jogador` possui dois campos de posição nullable (`posicao` e `posicao2`). O formulário exibe dois selects; o segundo é opcional. Validação impede que as duas posições sejam iguais. O método `getPosicaoDisplay()` retorna a representação formatada (ex: `"(Ala, Fixo)"`) usada nas telas de jogadores e montar times.

**Rationale**: Muitos jogadores atuam em mais de uma posição. Ter duas posições permite que o algoritmo de montagem de times considere a versatilidade do jogador e distribua os times com mais precisão. O campo continua opcional para não forçar preenchimento imediato.

## Risks / Trade-offs

- [Dados perdidos no deploy] → Mitigação: usar H2 file para persistência local; documentar localização do arquivo de dados.
- [30 jogadores em 2 times: seleção manual pode ser tediosa] → Mitigação: UI com checkboxes organizados para seleção rápida dos times na tela de registro de partida.
- [Empate de pontos no ranking] → Mitigação: em caso de empate de pontos, ordenar por número de vitórias como critério de desempate.
- [Senha do admin exposta em application.properties] → Mitigação: armazenar o hash BCrypt da senha (não a senha em texto plano); o arquivo properties não deve ser commitado com credenciais reais.
- [Sessão expirada enquanto o admin está registrando uma partida] → Mitigação: Spring Security redireciona para login; após autenticar, o usuário é redirecionado de volta à rota original.
