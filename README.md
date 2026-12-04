# Sistema Bancário

Projeto acadêmico desenvolvido durante o início da graduação em Sistemas de Informação, com o objetivo de criar um sistema bancário simples utilizando Java e MySQL.

A aplicação permite realizar operações bancárias básicas por meio de uma interface gráfica, como cadastro de usuários, consulta de saldo, depósitos e transferências.

## Funcionalidades

- Cadastro de usuários;
- Login e autenticação;
- Consulta de saldo;
- Realização de depósitos;
- Transferência entre contas;
- Registro de movimentações financeiras.

## Tecnologias utilizadas

- **Java:** desenvolvimento da aplicação;
- **Java Swing:** criação da interface gráfica;
- **MySQL:** armazenamento dos dados;
- **JDBC:** conexão e comunicação entre Java e MySQL;
- **Git e GitHub:** controle de versão e gerenciamento do código.

## Banco de dados

O projeto utiliza o MySQL para armazenar as informações dos usuários, contas e movimentações financeiras.

O banco de dados possui três tabelas principais:

- `clientes`: informações dos usuários cadastrados;
- `contas`: dados das contas e seus respectivos saldos;
- `movimentacoes`: registros das operações realizadas.

## Como executar

1. Tenha o Java e o MySQL instalados.
2. Crie o banco de dados utilizando o script SQL disponibilizado no projeto.
3. Configure as informações de conexão com o banco no arquivo `config/database.properties`.
4. Execute o arquivo `executar.bat` localizado na pasta `Screen`.

## Contexto acadêmico

Este projeto foi desenvolvido em equipe como parte de uma atividade acadêmica da graduação em Sistemas de Informação.

Durante o desenvolvimento, foram trabalhados conceitos fundamentais de programação, orientação a objetos, interfaces gráficas, manipulação de dados e integração com banco de dados.

O projeto representa uma experiência inicial de desenvolvimento de software e uma oportunidade de aplicar na prática os conhecimentos adquiridos durante a graduação.
