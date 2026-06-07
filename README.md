# Futebol Ranking

Sistema web para gerenciar campeonatos de futebol de salão, registrar partidas e acompanhar o ranking dos jogadores — feito para as peladas de sábado.

## Funcionalidades

- **Campeonatos** — crie e gerencie campeonatos com status (aberto/encerrado)
- **Jogadores** — cadastro com posição (goleiro, fixo, ala, meio-campo, atacante)
- **Montar times** — distribuição automática e equilibrada por posição (respeita a regra de um goleiro por time)
- **Partidas** — registro de resultados com placar e pontuação automática (vitória 3pts, empate 1pt, derrota 0pt)
- **Ranking** — classificação por pontos e desempate por vitórias
- **Área admin** — acesso protegido por login para registrar partidas e gerenciar dados

## Tecnologias

- Java 17
- Spring Boot 3.2
- Spring Security
- Spring Data JPA + H2 (banco em arquivo local)
- Thymeleaf

## Como rodar

**Pré-requisitos:** Java 17+ e Maven instalados.

```bash
git clone https://github.com/hcsilva/futebol-ranking.git
cd futebol-ranking
mvn spring-boot:run
```

Acesse: [http://localhost:8080](http://localhost:8080)

## Configuração

As credenciais de admin e o caminho do banco ficam em `src/main/resources/application.properties`:

```properties
app.admin.username=admin
app.admin.password=admin123

spring.datasource.url=jdbc:h2:file:./data/futebol
```

> Altere username e password antes de usar em produção.

O console do banco H2 fica disponível em `/h2-console` (útil para debug).

## Estrutura do projeto

```
src/main/java/com/meufutebol/ranking/
├── config/        # Segurança e configuração do admin
├── controller/    # Controllers MVC (campeonato, jogador, partida, ranking, times)
├── dto/           # Objetos de transferência de dados
├── model/         # Entidades JPA
├── repository/    # Repositórios Spring Data
└── service/       # Regras de negócio (ranking, montagem de times, etc.)

src/main/resources/templates/
├── auth/          # Página de login
├── campeonato/    # Gestão de campeonatos
├── jogadores/     # Lista de jogadores
├── layout/        # Template base
├── partidas/      # Registro e listagem de partidas
├── ranking/       # Tabela de classificação
└── times/         # Sorteio de times
```
