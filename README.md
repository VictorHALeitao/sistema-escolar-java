# Sistema Escolar em Java

Projeto desenvolvido para praticar e consolidar os fundamentos da linguagem Java e os conceitos de Programação Orientada a Objetos (POO).

## Objetivo

Desenvolver um sistema simples de gerenciamento de alunos, aplicando conceitos de orientação a objetos, validação de dados, encapsulamento e tratamento de exceções.

## Funcionalidades

- Cadastro de informações básicas do aluno, como nome e idade.
- Definição e consulta de notas.
- Validação de notas, permitindo valores entre 0 e 10.
- Cálculo da média do aluno.
- Verificação da situação acadêmica (aprovado ou reprovado).
- Controle de validade da média após alterações nas notas.
- Tratamento de exceções para operações inválidas.

## Conceitos praticados

- Classes e objetos.
- Encapsulamento.
- Modificadores de acesso (`private` e `public`).
- Métodos getters e setters.
- Estruturas condicionais.
- Validação de dados.
- Tratamento de exceções com `try/catch`.
- Exceções `IllegalArgumentException` e `IllegalStateException`.
- Organização e reutilização de código.

## Tecnologias

- Java
- JDK
- Visual Studio Code

## Como executar

1. Clone este repositório.
2. Abra o projeto em sua IDE ou terminal.
3. Compile os arquivos Java:

```bash
mkdir out
javac -d out src/Aluno.java src/AlunoTeste.java
```

4. Execute a classe principal:

```bash
java -cp out AlunoTeste
```

## Status do projeto

Projeto em desenvolvimento, com foco no aprendizado progressivo de Java e na aplicação prática dos fundamentos da programação orientada a objetos.