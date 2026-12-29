# BNA — Sistema Bancário

Sistema bancário desenvolvido como projeto de estudo, com API REST em Java e Spring Boot, banco de dados PostgreSQL e dashboard web em React. O objetivo é aplicar, num sistema com cara de produto, conceitos de arquitetura em camadas, integração com banco de dados e construção de interfaces que consomem a API.

## Visão geral

O BNA gerencia contas bancárias e transferências entre contas pela API. A interface web, ainda em desenvolvimento, apresenta um dashboard com as contas cadastradas e os saldos.

## Funcionalidades

### Back-end

- Cadastro, consulta, atualização e exclusão de contas bancárias
- Transferência de valores entre contas, com controle transacional
- Validação de regras de negócio e dos dados de entrada
- Tratamento centralizado de exceções
- Senha do banco fora do código, lida da variável de ambiente `DB_PASSWORD`

### Front-end

- Dashboard financeiro com as contas vindas da API
- Saldos individuais e saldo total calculado
- Interface responsiva em desenvolvimento

> Neste estágio, o projeto não implementa autenticação de usuários nem histórico de movimentações, e algumas opções de navegação do dashboard são apenas elementos visuais.

## Stack

- **Back-end:** Java 21, Spring Boot 4.2.0, Spring Data JPA/Hibernate, Bean Validation, PostgreSQL, Lombok, Gradle
- **Front-end:** React 19, TypeScript, Vite, Lucide React, Recharts

## Estrutura

```text
Banco-BNA-/
├── frontend/            # dashboard React + Vite
├── src/
│   ├── main/java/br/com/escola/bancaria/
│   │   ├── controller/  # endpoints REST
│   │   ├── service/     # regras de negócio
│   │   ├── dao/         # acesso a dados
│   │   ├── dto/         # objetos de transferência
│   │   ├── entity/      # entidades JPA
│   │   └── exception/   # tratamento de erros
│   └── test/            # testes
├── database.sql         # criação do banco e da tabela de contas
├── consulta_contas.sql  # consultas de apoio
└── build.gradle
```

## Como rodar

Pré-requisitos: JDK 21, PostgreSQL, Node.js e npm.

### 1. Banco de dados

Inicie o PostgreSQL e execute o arquivo `database.sql` uma única vez. Ele cria o banco `escola_bancaria`, a tabela `contas` e registros iniciais para testes.

A conexão padrão está em `src/main/resources/application.properties` (banco local `escola_bancaria`, porta 8080). A senha é lida da variável de ambiente `DB_PASSWORD` — defina-a com a senha do seu PostgreSQL antes de subir a API, sem publicar o valor no repositório.

No PowerShell:

```powershell
$env:DB_PASSWORD="sua-senha-local"
```

No Linux/macOS:

```bash
export DB_PASSWORD="sua-senha-local"
```

### 2. Back-end

Na raiz do projeto:

```bash
./gradlew bootRun
```

A API fica disponível em `http://localhost:8080`.

Para rodar os testes:

```bash
./gradlew test
```

### 3. Front-end

Em outro terminal:

```bash
cd frontend
npm install
npm run dev
```

A interface fica disponível em `http://localhost:5173`. O Vite encaminha as requisições `/api` para o back-end na porta 8080.

## Endpoints da API

Base URL: `http://localhost:8080/api`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/contas` | Lista todas as contas |
| GET | `/contas/{id}` | Consulta uma conta |
| POST | `/contas` | Cadastra uma conta |
| PUT | `/contas/{id}` | Atualiza uma conta |
| DELETE | `/contas/{id}` | Exclui uma conta |
| POST | `/transferencias` | Realiza uma transferência entre contas |

Exemplo de cadastro de conta:

```json
{
  "titular": "Maria Silva",
  "numero": "1004",
  "saldo": 500.00
}
```

## Autor

Projeto desenvolvido por [Jayme Santos](https://github.com/jaime2003santos25-hash).

## Aprendizados

Arquitetura em camadas com separação entre controller, service e acesso a dados; injeção de dependência no Spring; transações em operações que mexem com saldo; configuração sensível por variável de ambiente; e documentação da API pensando em quem vai consumi-la.

## Próximos passos

- Autenticação e autorização
- Histórico de movimentações
- Ampliar a cobertura de testes automatizados
- CI no GitHub Actions

## Licença

MIT
