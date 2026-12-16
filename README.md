# BNA — Sistema Bancário

Sistema bancário desenvolvido como projeto de estudo, utilizando Java, Spring Boot, PostgreSQL e React. O projeto tem como objetivo aplicar conceitos de desenvolvimento backend, integração com banco de dados, construção de APIs REST e desenvolvimento de interfaces web.

## Visão geral

O BNA possui uma API para gerenciamento de contas bancárias e realização de transferências entre contas. Também conta com uma interface web em desenvolvimento, com um dashboard para visualização dos dados bancários.

## Tecnologias utilizadas

### Backend
- Java 21
- Spring Boot 4.2.0
- Gradle 9.9.4
- Spring Data JPA
- Hibernate
- Bean Validation
- PostgreSQL
- Lombok

### Frontend
- React 19
- TypeScript 7
- Vite 8
- Lucide React
- Recharts

## Funcionalidades

### Backend
- Cadastro de contas bancárias.
- Consulta de todas as contas.
- Consulta de conta por identificador.
- Atualização de dados de uma conta.
- Exclusão de contas.
- Transferência de valores entre contas.
- Validação de regras de negócio.
- Controle transacional nas transferências.
- Tratamento centralizado de exceções.

### Frontend
- Dashboard financeiro.
- Consulta das contas cadastradas pela API.
- Exibição dos saldos individuais.
- Cálculo do saldo total das contas.
- Atualização dos dados apresentados.
- Interface responsiva em desenvolvimento.

**Observação:** o frontend ainda está em desenvolvimento. Algumas opções de navegação são apenas elementos visuais e ainda não possuem telas funcionais.

O projeto não implementa, neste estágio, autenticação de usuários ou histórico de movimentações.

## Estrutura do projeto

```text
ContaBancaria/
├── frontend/
│   ├── src/
│   │   ├── services/
│   │   ├── types/
│   │   ├── App.tsx
│   │   ├── App.css
│   │   └── index.css
│   ├── package.json
│   └── vite.config.ts
│
├── src/
│   ├── main/
│   │   ├── java/br/com/escola/bancaria/
│   │   │   ├── controller/
│   │   │   ├── dao/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   └── service/
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── database.sql
├── build.gradle
├── gradlew
└── README.md
```

## Pré-requisitos

Antes de executar o projeto, tenha instalado:

- Java Development Kit (JDK) 21.
- PostgreSQL.
- Node.js e npm.
- Git (opcional, para versionamento).

## Configuração do banco de dados

O projeto utiliza PostgreSQL.

As configurações padrão estão em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/escola_bancaria
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=validate
server.port=8080
```

### Criando o banco

1. Inicie o PostgreSQL.
2. Abra o pgAdmin ou outro cliente PostgreSQL.
3. Execute o arquivo `database.sql`.

O script cria o banco `escola_bancaria`, a tabela `contas` e registros iniciais para testes.

Execute o script de criação apenas uma vez em um banco ainda não configurado.

### Configurando a senha

A senha do PostgreSQL é lida por meio da variável de ambiente `DB_PASSWORD`.

No PowerShell, antes de iniciar o backend:

```powershell
$env:DB_PASSWORD = "SUA_SENHA_DO_POSTGRES"
```

Substitua o texto de exemplo pela senha configurada no seu PostgreSQL. Não publique sua senha no GitHub.

## Como executar o backend

Na pasta principal do projeto, configure a variável `DB_PASSWORD` e execute:

```powershell
.\gradlew bootRun
```

A API ficará disponível em:

```text
http://localhost:8080
```

## Como executar o frontend

Abra outro terminal PowerShell e entre na pasta do frontend:

```powershell
cd frontend
```

Instale as dependências:

```powershell
npm install
```

Inicie o servidor de desenvolvimento:

```powershell
npm run dev
```

A interface ficará disponível em:

```text
http://localhost:5173
```

O Vite está configurado para encaminhar as requisições `/api` para o backend na porta 8080.

## Endpoints da API

Base URL: `http://localhost:8080/api`

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/contas` | Lista todas as contas |
| GET | `/contas/{id}` | Consulta uma conta |
| POST | `/contas` | Cadastra uma conta |
| PUT | `/contas/{id}` | Atualiza uma conta |
| DELETE | `/contas/{id}` | Exclui uma conta |
| POST | `/transferencias` | Realiza uma transferência |

### Exemplo de cadastro de conta

```json
{
  "titular": "Maria Silva",
  "numero": "1004",
  "saldo": 500.00
}
```

### Exemplo de transferência

```json
{
  "contaOrigem": "1001",
  "contaDestino": "1002",
  "valor": 100.00,
  "simularFalha": false
}
```

As transferências possuem validações de negócio, incluindo verificação de saldo disponível e impedimento de transferência para a mesma conta.

## Testes e build

Para executar os testes do backend:

```powershell
.\gradlew test
```

Para gerar a versão de produção do frontend:

```powershell
cd frontend
npm run build
```

## Próximas melhorias

- Finalizar as telas de gerenciamento de contas.
- Implementar a interface de transferências.
- Aprimorar a experiência do dashboard.
- Desenvolver uma demonstração das funcionalidades.
- Criar uma aplicação Android utilizando Kotlin.

## Objetivo do projeto

O BNA é um projeto de aprendizado e evolução prática em desenvolvimento de software, explorando integração entre backend, frontend e banco de dados relacional.
