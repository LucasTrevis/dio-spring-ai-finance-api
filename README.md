# 💰 API de Controle Financeiro Inteligente

Projeto desenvolvido a partir do repositório de aprendizado Spring Boot da Digital Innovation One (DIO), com uma melhoria voltada à consulta inteligente de despesas utilizando **Spring AI e Tool Calling**.

## 📌 Sobre o projeto

A aplicação permite registrar e consultar transações financeiras, organizadas por categoria.

Como melhoria, foi implementada a possibilidade de realizar consultas financeiras em linguagem natural, permitindo que o usuário pergunte quanto gastou em determinado período, com ou sem filtro por categoria.

Exemplos:

- Quanto gastei neste mês?
- Quanto gastei com alimentação neste mês?
- Qual foi meu gasto com farmácia entre os dias 01/11/2026 e 15/11/2026?
- Quanto gastei com automóvel na última semana?

O Spring AI interpreta a solicitação e utiliza ferramentas integradas à aplicação para consultar os dados reais armazenados no banco de dados.

## 🎯 Objetivo da melhoria

O objetivo foi ampliar as funcionalidades da API original, tornando as consultas financeiras mais simples e acessíveis.

A melhoria implementada contempla:

- Inclusão da data nas transações financeiras.
- Consulta de despesas por intervalo de datas.
- Consulta de despesas por categoria e intervalo de datas.
- Cálculo automático do total gasto no período.
- Integração do cálculo financeiro com o Spring AI Tool Calling.
- Interpretação de datas relativas, como hoje, ontem, este mês e semana passada, utilizando a data atual como referência.

## 🚀 Funcionalidades

### Funcionalidades originais

- Cadastro de transações financeiras.
- Consulta de transações por categoria.
- Integração com modelo de inteligência artificial.
- Transcrição de áudio em texto.
- Geração de resposta em áudio.

### Funcionalidades adicionadas

- Registro da data de cada transação.
- Definição automática da data atual quando uma transação é cadastrada sem data informada.
- Possibilidade de informar uma data específica, inclusive datas passadas.
- Consulta de transações dentro de um intervalo de datas.
- Consulta de despesas filtradas por categoria.
- Soma dos valores das transações encontradas.
- Disponibilização do cálculo financeiro como ferramenta para o Spring AI.

## 🧠 Como funciona a inteligência artificial

A melhoria utiliza o recurso **Tool Calling** do Spring AI.

Em vez de deixar a inteligência artificial inventar ou estimar valores, a aplicação disponibiliza uma ferramenta que executa o cálculo utilizando os registros existentes no banco de dados.

O fluxo funciona da seguinte maneira:

1. O usuário realiza uma solicitação por áudio.
2. A aplicação utiliza o modelo de transcrição para converter o áudio em texto.
3. O Spring AI interpreta a solicitação.
4. Quando necessário, a inteligência artificial aciona a ferramenta `calculate-expenses`.
5. A ferramenta utiliza o caso de uso responsável pelo cálculo.
6. O repositório consulta as transações no banco de dados.
7. A aplicação soma os valores encontrados.
8. O resultado é enviado ao modelo de inteligência artificial para a elaboração da resposta.
9. A resposta é convertida em áudio e devolvida ao usuário.

### Ferramenta adicionada

**`calculate-expenses`**

Responsável por calcular o total de despesas dentro de um período, com possibilidade de filtrar por categoria.

Parâmetros:

- `startDate`: data inicial da consulta.
- `endDate`: data final da consulta.
- `category`: categoria desejada, opcional.

O cálculo utiliza os valores armazenados em centavos, evitando operações financeiras baseadas em aproximações de valores informados pela inteligência artificial.

## 🗂️ Categorias disponíveis

| Categoria | Descrição |
|---|---|
| `GROCERIES` | Mercado e alimentação |
| `PHARMA` | Farmácia e medicamentos |
| `AUTO` | Despesas com automóvel |

## 📅 Regras de negócio

- Toda nova transação deve possuir uma data.
- Quando a data não é informada, a aplicação utiliza a data atual.
- É possível cadastrar transações com datas passadas.
- O cálculo considera somente transações dentro do período solicitado.
- Quando uma categoria é informada, somente transações daquela categoria são consideradas.
- Quando nenhuma categoria é informada, o cálculo considera todas as categorias.
- A data inicial não pode ser posterior à data final.
- Os valores financeiros são armazenados em centavos.
- Registros antigos sem data conhecida não devem ser considerados em consultas por período.

## 🏗️ Estrutura e organização

O projeto segue uma organização em camadas, separando as responsabilidades da aplicação.

```text
src
├── main
│   ├── java
│   │   └── dio
│   │       └── budgeting
│   │           ├── application
│   │           │   ├── CalculateExpensesTool.java
│   │           │   ├── CalculateExpensesUseCase.java
│   │           │   ├── ListTransactionsByCategoryUseCase.java
│   │           │   └── PersistTransactionUseCase.java
│   │           │
│   │           ├── domain
│   │           │   ├── Category.java
│   │           │   ├── Transaction.java
│   │           │   └── TransactionRepository.java
│   │           │
│   │           └── infrastructure
│   │               ├── http
│   │               │   ├── TransactionController.java
│   │               │   ├── request
│   │               │   └── response
│   │               │
│   │               └── persistence
│   │                   ├── entity
│   │                   └── repository
│   │
│   └── resources
│       ├── application.properties
│       └── prompts
│           └── system-message.st
│
└── test
    └── java
        └── dio
            └── budgeting
                └── application
                    └── CalculateExpensesUseCaseTest.java
```

### Principais classes adicionadas

| Classe | Responsabilidade |
|---|---|
| `CalculateExpensesUseCase` | Executa a regra de cálculo das despesas. |
| `CalculateExpensesTool` | Disponibiliza o cálculo para o Spring AI por meio de Tool Calling. |
| `CalculateExpensesUseCaseTest` | Testa o cálculo geral e o cálculo filtrado por categoria. |

### Classes modificadas

- `Transaction.java`: inclusão da data da transação.
- `TransactionEntity.java`: persistência da nova informação.
- `TransactionRepository.java`: inclusão dos métodos de consulta por período.
- `TransactionEntityRepository.java`: consultas derivadas por data e categoria.
- `JpaTransactionRepository.java`: implementação das novas consultas.
- `PersistTransactionInput.java`: inclusão da data na entrada do cadastro.
- `PersistTransactionUseCase.java`: definição da data atual quando não informada.
- `TransactionRequest.java`: suporte ao envio da data pela API.
- `TransactionController.java`: registro da nova ferramenta no ChatClient e disponibilização da data atual para interpretação de solicitações.

## 🛠️ Tecnologias utilizadas

- Java 25
- Spring Boot 4
- Spring AI 2.0.0-M4
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL 9
- Gradle
- OpenAI API
- JUnit 5
- Mockito

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java 25 instalado.
- Git instalado.
- Docker e Docker Compose para iniciar o banco de dados configurado no projeto.
- Uma chave de API da OpenAI para utilizar os recursos de inteligência artificial.

### 1. Clonar o repositório

```bash
git clone https://github.com/digitalinnovationone/dio-spring-boot-learning-track.git
```

### 2. Acessar a pasta do projeto

```bash
cd dio-spring-boot-learning-track/05-spring-ai
```

### 3. Configurar a chave da OpenAI

Configure a variável de ambiente `OPENAI_API_KEY` com sua chave da API.

No PowerShell:

```powershell
$env:OPENAI_API_KEY="SUA_CHAVE_AQUI"
```

Não compartilhe sua chave e não a coloque diretamente no código ou no repositório.

### 4. Iniciar o banco de dados

Na pasta do projeto, execute:

```bash
docker compose up -d
```

O arquivo `compose.yml` configura o serviço MySQL utilizado pela aplicação.

### 5. Executar a aplicação

No PowerShell:

```powershell
.\gradlew.bat bootRun
```

## 🌐 Endpoints da API

A API disponibiliza os seguintes endpoints:

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/transactions` | Cadastra uma transação. |
| GET | `/transactions/{category}` | Lista transações por categoria. |
| POST | `/transactions/ai` | Recebe áudio, interpreta a solicitação e devolve resposta em áudio. |

### Exemplo de cadastro

Requisição:

```http
POST /transactions
Content-Type: application/json
```

Corpo:

```json
{
  "description": "Compra no supermercado",
  "category": "GROCERIES",
  "amount": 15000,
  "date": "2026-11-28"
}
```

O valor `15000` representa R$ 150,00, pois os valores são informados em centavos.

O campo `date` pode ser omitido. Nesse caso, será utilizada a data atual.

### Exemplo de consulta por categoria

```http
GET /transactions/GROCERIES
```

### Exemplo de consulta por áudio

```http
POST /transactions/ai
Content-Type: multipart/form-data
```

Envie um arquivo de áudio no campo `file`, contendo uma pergunta como:

"Quanto gastei com alimentação neste mês?"

A aplicação transcreve o áudio, interpreta a solicitação, consulta as transações e retorna uma resposta em áudio.

## 🧪 Testes

Foi criado um teste unitário para validar a regra de cálculo financeiro.

Os cenários cobertos são:

1. Cálculo de despesas considerando todas as categorias dentro de um período.
2. Cálculo de despesas considerando somente uma categoria dentro de um período.

Para executar os testes específicos:

```powershell
.\gradlew.bat test --tests "dio.budgeting.application.CalculateExpensesUseCaseTest"
```

Também foi realizada a compilação do projeto:

```powershell
.\gradlew.bat clean compileJava
```

### Resultados obtidos durante o desenvolvimento

- Compilação Java: concluída com sucesso.
- Testes unitários de `CalculateExpensesUseCase`: concluídos com sucesso.
- Teste de inicialização do contexto Spring: apresentou falha de criação do DataSource devido à indisponibilidade ou configuração do banco de dados MySQL no ambiente de execução.
- Testes de integração dependentes da OpenAI: não foram validados nesta etapa.

Portanto, a compilação e os testes unitários foram validados, mas a execução completa da aplicação e os testes de integração ainda dependem da configuração do ambiente.

## 📌 Observações

- A aplicação utiliza o MySQL para persistência das transações.
- Os recursos de inteligência artificial dependem de uma chave válida da OpenAI.
- Transações antigas que não possuem uma data conhecida não entram nos cálculos por período.
- A interpretação de perguntas em linguagem natural depende do modelo de inteligência artificial e das instruções fornecidas no prompt.

## 👨‍💻 Sobre o desenvolvimento

Esta melhoria foi desenvolvida como parte do desafio de evolução de API da Digital Innovation One, com o objetivo de praticar Java, Spring Boot, persistência de dados e integração com inteligência artificial.

O foco foi transformar uma API de controle financeiro em uma aplicação capaz de responder perguntas sobre despesas utilizando dados reais, por meio de ferramentas disponibilizadas ao modelo de IA.

---

**Projeto de estudo | DIO | Java e Spring Boot**
