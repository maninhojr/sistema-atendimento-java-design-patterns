# Sistema de Atendimento — Chain of Responsibility

Projeto acadêmico em **Java puro** que demonstra o padrão de projeto comportamental **Chain of Responsibility (Cadeia de Responsabilidade)**.

## Objetivo

Simular o registro e o encaminhamento de solicitações para os setores Financeiro, Suporte Técnico e Administrativo. Cada responsável verifica se consegue tratar a solicitação. Caso não seja sua responsabilidade, encaminha para o próximo elo da cadeia. O Atendimento Geral é o último elo e recebe os assuntos não classificados pelos setores anteriores.

## Como o padrão foi aplicado

A cadeia é montada nesta ordem:

`Financeiro → Suporte Técnico → Administrativo → Atendimento Geral`

- `Atendente`: define o contrato comum dos responsáveis.
- `AtendenteBase`: mantém a referência para o próximo responsável e implementa o encaminhamento.
- `AtendenteFinanceiro`, `AtendenteTecnico` e `AtendenteAdministrativo`: verificam o tipo da solicitação e tratam o que lhes compete.
- `AtendenteGeral`: atua como último elo da cadeia.
- `Solicitacao` e `TipoSolicitacao`: representam os dados recebidos.
- `Main`: apresenta o menu, registra a solicitação e inicia o fluxo.

**Vantagem:** quem registra uma solicitação não precisa conhecer todos os setores nem decidir diretamente qual classe deve tratá-la. Novos responsáveis podem ser adicionados à cadeia sem concentrar todas as regras em uma única classe.

## Requisitos

- JDK 17 ou superior.
- Terminal, Prompt de Comando ou uma IDE Java (por exemplo, IntelliJ IDEA, Eclipse ou VS Code com suporte a Java).

## Como executar no Windows

1. Baixe ou clone este repositório.
2. Abra o terminal na pasta do projeto.
3. Compile os arquivos:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src/main/java -Filter *.java).FullName
```

4. Execute o programa:

```powershell
java -cp out br.com.claiton.atendimento.Main
```

## Exemplo de uso

```text
Selecione o tipo de solicitação:
1 - Financeiro
2 - Suporte técnico
3 - Administrativo
4 - Outro assunto
0 - Sair
Opção: 2
Descreva sua solicitação: Não consigo acessar o sistema

Solicitação registrada em 01/12/2026 14:00.
Descrição: Não consigo acessar o sistema
Encaminhamento:
[SUPORTE TÉCNICO] Solicitação recebida e encaminhada para análise.
```

*A data e o horário são gerados no momento da execução.*

## Estrutura do projeto

```text
chain-responsibility-atendimento/
├── src/
│   └── main/java/br/com/claiton/atendimento/
│       ├── Main.java
│       ├── handler/
│       │   ├── Atendente.java
│       │   ├── AtendenteBase.java
│       │   ├── AtendenteFinanceiro.java
│       │   ├── AtendenteTecnico.java
│       │   ├── AtendenteAdministrativo.java
│       │   └── AtendenteGeral.java
│       └── model/
│           ├── Solicitacao.java
│           └── TipoSolicitacao.java
├── .gitignore
└── README.md
```

## Conceito

O Chain of Responsibility permite passar uma solicitação por uma sequência de objetos responsáveis. Cada objeto decide se trata a solicitação ou se a encaminha ao próximo. Isso reduz o acoplamento entre quem envia a solicitação e quem a processa.

## Autor

Claiton Alex Warta Junior

Projeto desenvolvido para estudo de Padrões de Projeto (Design Patterns) em Java.


## Outros projetos no repositório

- [API de Orçamento com Spring Boot e Spring AI](./api-orcamento-spring-ai/README.md) — integração de IA para registrar e consultar despesas por comandos de voz, com validações e testes unitários.
