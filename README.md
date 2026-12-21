# FinBot

O FinBot é uma API de assistente financeiro inteligente desenvolvida com Java 21, Spring Boot e Spring AI. O projeto explora a integração de inteligência artificial generativa ao gerenciamento de transações financeiras, utilizando o modelo Qwen 3 por meio do Ollama.

## Requisitos

- JDK 21
- Apache Maven (ou Maven Wrapper)
- Ollama

## Configuração

Clone o repositório:

```bash
git clone https://github.com/salerinhow/FinBot.git
cd FinBot
```

Baixe o modelo utilizado pela aplicação:

```bash
ollama pull qwen3:4b
```

Certifique-se de que o Ollama esteja instalado e em execução antes de iniciar a aplicação.

## Execução

Execute a aplicação utilizando o Maven Wrapper.

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS:

```bash
./mvnw spring-boot:run
```

## Endpoints

### Assistente de IA

`POST /ai/chat`

Recebe mensagens em texto e retorna respostas geradas pelo modelo de inteligência artificial.

Exemplo de requisição:

```json
{
  "message": "Olá, FinBot!"
}
```

### Transações financeiras

`POST /transactions`

Realiza o cadastro de uma transação financeira.

`GET /transactions`

Retorna as transações cadastradas na aplicação.

## Integração com inteligência artificial

### Spring AI

Utilizado para integrar o modelo de linguagem à aplicação por meio do `ChatClient`, permitindo o processamento de mensagens e a geração de respostas.

### Ollama

Responsável pela execução local do modelo de linguagem, dispensando a utilização de serviços externos de IA.

### Qwen 3

Modelo de linguagem utilizado para interpretar mensagens e gerar respostas em português brasileiro.

## Estrutura do projeto

```text
src/main/java/br/com/finbot/
├── FinbotApplication.java
├── config/
│   └── AiConfig.java
├── controller/
│   ├── AiController.java
│   └── TransactionController.java
├── dto/
│   ├── ChatRequest.java
│   └── ChatResponse.java
├── model/
│   ├── Transaction.java
│   └── TransactionType.java
├── repository/
│   └── TransactionRepository.java
└── service/
    ├── AiService.java
    └── TransactionService.java
```

## Desenvolvimento

Projeto desenvolvido como parte do Bootcamp Java com IA, da DIO, com o objetivo de explorar a integração entre aplicações Java, Spring Boot e inteligência artificial generativa.

A implementação utiliza arquitetura em camadas, injeção de dependências, endpoints REST e integração com modelos de linguagem executados localmente.
