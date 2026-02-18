# Cadastro de Usuários - API REST

Projeto simples de API REST feito com Spring Boot para praticar:

- CRUD
- JPA / Hibernate
- PostgreSQL
- Organização em camadas (Controller, Service, Repository)

## Tecnologias

- Java 24
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok

## Estrutura

O projeto está organizado em:

- controller → endpoints da API  
- service → regras de negócio  
- repository → acesso ao banco  
- entity → classe que representa o usuário  

## Funcionalidades

- Criar usuário
- Listar todos usuários
- Buscar por ID
- Buscar por email
- Buscar por nome
- Atualizar usuário
- Deletar usuário

## Modo de usar

1. Criar um banco no PostgreSQL:
CREATE DATABASE cadastro_usuario;

Configurar o application.properties com usuário e senha do seu banco. (Eu utilizei variáveis de ambiente do sistema para maior segurança)  
Rodar a aplicação.
A API roda na porta: http://localhost:8081  (Caso queira alterar a porta, modifique o arquivo application.properties na pasta resources)
