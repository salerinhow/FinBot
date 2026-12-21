# FinBot

O FinBot é uma API de assistente financeiro inteligente desenvolvida com Java 21, Spring Boot e Spring AI. O projeto integra inteligência artificial generativa ao gerenciamento de transações financeiras, utilizando o modelo Qwen 3 por meio do Ollama.

A aplicação permite interagir por texto e voz, interpretar solicitações em linguagem natural, executar operações financeiras com Tool Calling e gerar respostas em áudio.

## Requisitos

- **JDK 21** ou superior.
- **Apache Maven** ou Maven Wrapper.
- **Ollama** instalado.
- **Qwen 3 (4B)**.

## Configuração

Clone o repositório:

```bash
git clone https://github.com/salerinhow/FinBot.git
cd FinBot
```

Baixe o modelo:

```bash
ollama pull qwen3:4b
```

Certifique-se de que o Ollama esteja em execução.

## Execução

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**Linux ou macOS:**

```bash
./mvnw spring-boot:run
```

## Endpoints

### Assistente de IA

**POST `/ai/chat`**

Envia mensagens ao assistente e recebe respostas geradas pela IA.

Exemplo de requisição:

```json
{
  "message": "Olá, FinBot!"
}
```

### Transações financeiras

**POST `/transactions`**

Cadastra receitas e despesas.

**GET `/transactions`**

Consulta as transações cadastradas.

## Integração com inteligência artificial

### Spring AI
Integra o modelo de linguagem à aplicação Java por meio do ChatClient e permite executar operações financeiras utilizando Tool Calling.

### Ollama
Executa localmente o modelo de inteligência artificial.

### Qwen 3
Modelo utilizado para interpretar solicitações em linguagem natural e gerar respostas em português brasileiro.

## Estrutura do projeto

```text
FinBot/
├── src/
│   ├── main/
│   │   ├── java/br/com/finbot/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── tools/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Desenvolvimento

Desenvolvido com Java 21 e Spring Boot, o FinBot aplica conceitos de APIs REST, arquitetura em camadas, injeção de dependências e inteligência artificial generativa.

O projeto integra processamento de linguagem natural, reconhecimento de voz, síntese de voz e Tool Calling para conectar a IA às operações financeiras.

Desenvolvido como projeto de estudo durante o **Bootcamp Java com IA da DIO**.
