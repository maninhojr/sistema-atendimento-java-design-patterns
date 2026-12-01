# API de Orçamento com Spring Boot e Spring AI

Projeto de estudo baseado no módulo **05 - Spring AI** da trilha Spring Boot da Digital Innovation One (DIO).

A aplicação gerencia transações financeiras e integra recursos de IA para interpretar comandos de voz em português, acionar ferramentas da própria aplicação e responder por áudio.

> **Origem da implementação:** [DIO - Spring Boot Learning Track / 05-spring-ai](https://github.com/digitalinnovationone/dio-spring-boot-learning-track/tree/main/05-spring-ai). Esta versão mantém a arquitetura didática do projeto-base e acrescenta validações de entrada, tratamento de erros e testes unitários.

## O que a API faz

- Registra uma transação financeira por endpoint REST.
- Consulta transações por categoria.
- Recebe um arquivo de áudio no endpoint `POST /transactions/ai`.
- Transcreve o áudio para texto com Spring AI.
- Usa o `ChatClient` e Tool Calling para decidir entre registrar uma despesa ou consultar uma categoria.
- Converte a resposta final em áudio MP3.

## Melhorias implementadas nesta versão

1. **Validação no caso de uso:** descrição obrigatória, limite de 120 caracteres, valor positivo em centavos e categoria obrigatória. A validação fica no objeto de entrada, protegendo o fluxo REST e o Tool Calling.
2. **Validação REST:** uso de Bean Validation no corpo da requisição.
3. **Tratamento de erros:** respostas HTTP 400 com mensagem clara para entradas inválidas.
4. **Testes unitários:** cobertura das regras de validação do comando de persistência.
5. **Proteção de credenciais:** a chave da OpenAI é lida da variável de ambiente `OPENAI_API_KEY`; nunca coloque a chave no código ou no GitHub.

## Tecnologias

- Java 25
- Spring Boot 4.0.5
- Spring AI 2.0.0-M4
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL 9.6
- Gradle 9.4.1
- JUnit 5

## Pré-requisitos

- JDK 25 configurado no `JAVA_HOME`.
- Gradle 9.4.1.
- Docker Desktop em execução (para iniciar o MySQL pelo Compose).
- Uma chave de API da OpenAI com acesso aos modelos configurados.

## Configuração no Windows (PowerShell)

Na pasta deste projeto, configure a chave apenas na sessão atual do terminal:

```powershell
$env:OPENAI_API_KEY="SUA_CHAVE_AQUI"
```

Não compartilhe a chave e não a salve em arquivos versionados.

## Como executar

Com Docker Desktop aberto:

```powershell
docker compose up -d
gradle bootRun
```

A aplicação inicia em `http://localhost:8080`. O serviço MySQL é disponibilizado na porta local `3307`; o Spring Boot Docker Compose gerencia a conexão em desenvolvimento.

Para executar os testes unitários:

```powershell
gradle test
```

## Endpoints principais

### Registrar transação

`POST /transactions`

Exemplo de JSON:

```json
{
  "description": "Compras no mercado",
  "category": "GROCERIES",
  "amount": 12590
}
```

O campo `amount` é informado em centavos. O exemplo representa R$ 125,90.

Categorias aceitas: `GROCERIES`, `PHARMA` e `AUTO`.

### Consultar por categoria

`GET /transactions/GROCERIES`

### Registrar ou consultar por voz

`POST /transactions/ai` com `multipart/form-data`, campo de arquivo chamado `file`. A resposta é um arquivo MP3.

## Testando com curl

Registro:

```bash
curl -X POST http://localhost:8080/transactions \
  -H "Content-Type: application/json" \
  -d '{"description":"Compras no mercado","category":"GROCERIES","amount":12590}'
```

Consulta:

```bash
curl http://localhost:8080/transactions/GROCERIES
```

Áudio (substitua `gravacao.m4a` por um arquivo de áudio válido):

```bash
curl -X POST http://localhost:8080/transactions/ai \
  -F "file=@gravacao.m4a" \
  --output resposta.mp3
```

## Arquitetura

- `domain`: entidades, categorias e contrato do repositório.
- `application`: casos de uso compartilhados pelo REST e pelas ferramentas de IA.
- `infrastructure/http`: endpoints REST e tratamento de erros.
- `infrastructure/persistence`: adaptação para persistência JPA/MySQL.
- `resources/prompts`: instruções do assistente financeiro.

## Limitações e observações

- A funcionalidade de áudio e o Tool Calling dependem de uma chave válida da OpenAI e de acesso aos modelos configurados.
- Os testes unitários das validações não exigem chamadas à OpenAI.
- Os testes de integração com serviços externos não são executados como parte dos testes unitários padrão.
- Este projeto é educacional e não deve ser usado como sistema financeiro de produção sem controles adicionais, autenticação e revisão de segurança.

## Referência

[Repositório original da DIO](https://github.com/digitalinnovationone/dio-spring-boot-learning-track/tree/main/05-spring-ai)

Desenvolvido por **Claiton Alex Warta Junior** como evolução prática do desafio de Spring AI da DIO.
