# FinBot

O FinBot é uma API de assistente financeiro inteligente desenvolvida com Java 21, Spring Boot e Spring AI. O projeto explora a integração de inteligência artificial generativa ao gerenciamento de transações financeiras, utilizando o modelo Qwen 3 por meio do Ollama.

A aplicação permite interagir com um assistente financeiro por meio de mensagens de texto e comandos de voz, interpretar solicitações em linguagem natural, executar operações financeiras utilizando Tool Calling e gerar respostas em áudio.

## Requisitos

Para executar o projeto, é necessário ter instalado:

- **JDK 21** ou superior.
- **Apache Maven** ou Maven Wrapper.
- **Ollama**, para execução local do modelo de inteligência artificial.
- **Qwen 3 (4B)**, modelo utilizado pelo assistente.

## Configuração

Clone o repositório:

```bash
git clone https://github.com/salerinhow/FinBot.git
cd FinBot
```

Baixe o modelo utilizado pelo projeto:

```bash
ollama pull qwen3:4b
```

Certifique-se de que o Ollama esteja em execução e que o modelo tenha sido baixado corretamente.

## Execução

Com o ambiente configurado, execute a aplicação utilizando o Maven Wrapper.

**Windows:**

```bash
.\mvnw.cmd spring-boot:run
```

**Linux ou macOS:**

```bash
./mvnw spring-boot:run
```

Após a inicialização, a API estará disponível em:

```text
http://localhost:8080
```

## Endpoints

### Assistente de IA

**POST `/ai/chat`**

Permite enviar mensagens ao assistente financeiro e receber respostas geradas pelo modelo de inteligência artificial.

Exemplo de requisição:

```json
{
  "message": "Olá, FinBot!"
}
```

### Transações financeiras

**POST `/transactions`**

Permite cadastrar uma nova transação financeira, incluindo receitas e despesas.

**GET `/transactions`**

Retorna as transações financeiras cadastradas.

## Integração com inteligência artificial

### Spring AI

Utilizado para integrar o modelo de linguagem à aplicação Java por meio do ChatClient. Também permite a utilização de Tool Calling, possibilitando que a inteligência artificial acione ferramentas implementadas em Java para executar operações financeiras.

### Ollama

Responsável pela execução local do modelo de inteligência artificial, permitindo que a aplicação utilize recursos de IA por meio de um serviço local.

### Qwen 3

Modelo de linguagem utilizado pelo FinBot para interpretar mensagens, compreender solicitações em linguagem natural e gerar respostas em português brasileiro.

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

O FinBot foi desenvolvido utilizando Java 21 e Spring Boot, explorando conceitos de desenvolvimento de APIs REST, arquitetura em camadas, injeção de dependências e integração com inteligência artificial generativa.

O projeto também utiliza recursos de processamento de linguagem natural, reconhecimento de voz, síntese de voz e Tool Calling, conectando as capacidades do modelo de IA às funcionalidades financeiras implementadas na aplicação.

Desenvolvido como projeto de estudo durante o Bootcamp Java com IA da DIO.
