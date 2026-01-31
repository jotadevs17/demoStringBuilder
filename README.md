# Social Media Post Simulation

Este projeto consiste em uma aplicação Java focada em exercitar os fundamentos da Programação Orientada a Objetos, especificamente o conceito de Composição de Objetos e manipulação eficiente de Strings.

O sistema simula o comportamento de uma postagem de rede social, onde um Post contém múltiplos Comentários associados, demonstrando o relacionamento "tem-um" (has-a) entre as entidades.

## Tecnologias e Conceitos

* **Java**: Linguagem core do projeto.
* **POO (Programação Orientada a Objetos)**: Foco em design de classes e encapsulamento.
* **Composição**: Implementação de relacionamento entre classes (Post contendo uma lista de objetos Comment).
* **StringBuilder**: Utilização da classe StringBuilder para concatenação de strings de alta performance, evitando a sobrecarga de memória comum ao uso do operador "+" em loops.
* **Date Manipulation**: Formatação de datas e horas utilizando SimpleDateFormat.

## Estrutura do Projeto

O projeto está dividido em duas entidades principais:

1.  **Post**: Representa a postagem principal. Contém data, título, conteúdo, contagem de likes e uma lista de comentários.
2.  **Comment**: Entidade simples que representa o texto de um comentário vinculado a um post.

A lógica de apresentação (toString) foi centralizada na classe Post, utilizando um buffer de string para montar a saída final de forma otimizada.

## Como executar

Certifique-se de ter o Java (JDK) instalado em sua máquina.

1.  Clone o repositório.
2.  Navegue até a pasta do projeto.
3.  Compile e execute o arquivo principal localizado em `src/application/Program.java`.
