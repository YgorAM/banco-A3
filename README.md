# Sistema Bancário

Projeto acadêmico desenvolvido durante o início da graduação em Sistemas de Informação, com o objetivo de criar um sistema bancário simples utilizando Java e MySQL.

A aplicação permite realizar operações bancárias básicas por meio de uma interface gráfica, incluindo cadastro de usuários, consulta de saldo, depósitos e transferências entre contas.

## Funcionalidades

- Cadastro de usuários;
- Login de usuários;
- Consulta de saldo;
- Realização de depósitos;
- Transferências entre contas;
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

- `clientes`: armazena as informações dos usuários cadastrados;
- `contas`: armazena os dados das contas e seus respectivos saldos;
- `movimentacoes`: registra as operações realizadas no sistema.

## Como executar

1. Tenha o Java e o MySQL instalados.
2. Crie o banco de dados `database_banco` e as tabelas necessárias no MySQL.
3. Crie o arquivo `config/database.properties` dentro da pasta `Screen`, configurando as informações locais de conexão com o banco de dados.
4. Abra o terminal na pasta `Screen` e execute o comando `.\executar.bat`.

**Observação:** o arquivo `database.properties` contém configurações locais e não é disponibilizado no repositório por segurança.

## Contexto acadêmico

Este projeto foi desenvolvido em equipe como parte de uma atividade acadêmica da graduação em Sistemas de Informação.

Durante o desenvolvimento, foram trabalhados conceitos fundamentais de programação, orientação a objetos, criação de interfaces gráficas, manipulação de dados e integração com banco de dados.

O projeto representa uma experiência inicial de desenvolvimento de software e uma oportunidade de aplicar, na prática, os conhecimentos adquiridos durante a graduação.
