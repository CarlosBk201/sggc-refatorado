# SGGC – Sistema de Gestão de Gastos Condominiais

## Status do Projeto

Refatoração concluída – Etapa 6 do Projeto Integrador.

## Objetivo do Software

O SGGC é um sistema desktop desenvolvido em Java para auxiliar no gerenciamento de gastos condominiais, permitindo o controle de casas, despesas e pagamentos por meio de uma interface gráfica integrada a um banco de dados MySQL.

Nesta etapa, o projeto passou por uma refatoração com foco na separação de responsabilidades, organização da arquitetura e aplicação de boas práticas de desenvolvimento.

## Tecnologias Aplicadas

- Java 17
- Java Swing
- Jakarta Persistence (JPA)
- EclipseLink
- MySQL
- Maven
- NetBeans
- IntelliJ IDEA
- Git e GitHub

## Arquitetura do Projeto

O sistema foi organizado em camadas para separar as responsabilidades:

- **config:** configurações e conexão com o banco de dados.
- **model:** entidades que representam os dados do sistema.
- **repository:** classes DAO responsáveis pelas operações de persistência.
- **service:** regras de negócio e validações.
- **view:** interfaces gráficas do sistema.

Essa organização facilita a manutenção, a reutilização e a evolução do código.

## Funcionalidades do Sistema

- Autenticação administrativa.
- Cadastro, consulta, edição e exclusão de casas.
- Cadastro, consulta, edição e exclusão de despesas.
- Cadastro, consulta, edição e exclusão de pagamentos.
- Integração com banco de dados MySQL.
- Validação de dados e regras de negócio.
- Utilização de `BigDecimal` para valores monetários.

## Testes

O projeto possui testes executados por meio da classe principal (`Main`), utilizando o argumento `--test`.

Os testes contemplam:

- Validação de dados e regras de negócio.
- Persistência de despesas no banco de dados.
- Persistência de pagamentos no banco de dados.
- Inserção, consulta, atualização e exclusão de registros.
- Verificação de valores monetários com `BigDecimal`.

## Configuração do Ambiente

Para executar o projeto, é necessário configurar as seguintes variáveis de ambiente:

- `SGGC_DB_USER`
- `SGGC_DB_PASSWORD`
- `SGGC_ADMIN_EMAIL`
- `SGGC_ADMIN_PASSWORD`

As credenciais não são armazenadas diretamente no código-fonte.

Também é necessário possuir o MySQL instalado e configurar o banco de dados utilizado pelo projeto.

## Desenvolvedor

Carlos Daniel

## Repositório

[SGGC – Projeto Refatorado](https://github.com/CarlosBk201/sggc-refatorado)
