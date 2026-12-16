# GPC Backend API

API REST do **GPC – Gestão de Privilégios Congregacionais**, uma ferramenta de apoio aos anciãos das congregações das Testemunhas de Jeová na organização das suas designações.

A primeira versão é dedicada à responsabilidade do **superintendente de serviço**, facilitando o acompanhamento dos publicadores.

> Projeto em desenvolvimento.

## Tecnologias

- Java 25
- Spring Boot 4.2
- Spring Modulith (monolito modular)
- Spring Data JPA / Hibernate
- PostgreSQL 18
- Flyway (migrações de banco)
- Docker e Docker Compose
- JUnit, Mockito e Testcontainers (testes)
- Lombok
- Maven

## Como rodar

Pré-requisitos: Java 25 e Docker com Docker Compose.

```bash
cd gpc-api
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Com o perfil `dev`, o Spring Boot sobe automaticamente o PostgreSQL definido em `compose.yaml` e configura a conexão. A API fica disponível em `http://localhost:8080`.

Para rodar os testes (o Docker precisa estar rodando):

```bash
./mvnw test
```

## Arquitetura

Monolito modular organizado por funcionalidade: cada módulo é um pacote com as próprias entidades, repositórios, serviços e controllers. O banco é versionado com migrações do Flyway.

## Organização

O desenvolvimento segue Scrum, com sprints organizadas por funcionalidade, e o acompanhamento das tarefas é feito em quadros Kanban (A fazer → Em desenvolvimento → Testes/Revisão → Documentação → Pronto).

## Roadmap

- [x] Estrutura base: perfis, banco com Docker, Flyway e ambiente de testes
- [ ] Sprint 1 – Login e publicadores
- [ ] Sprint 2 – Grupos
- [ ] Sprint 3 – Mensageria (em estudo)
- [ ] Sprint 4 – Relatórios
- [ ] Sprint 5 – Saídas de campo e dirigentes
- [ ] Sprint 6 – Painel de visão geral
- [ ] Sprint 7 – Territórios

## Equipe

Projeto desenvolvido em dupla:

- **Backend (este repositório):** Bianca Andrade
- **Frontend:** ----, consumindo esta API

## Autora

**Bianca Andrade**

[LinkedIn](https://www.linkedin.com/in/andradebianca/) · [GitHub](https://github.com/andradebianca)