# SGGC – Sistema de Gestão de Gastos Condominiais

## 1. Sobre o Projeto

O SGGC (Sistema de Gestão de Gastos Condominiais) é um sistema desktop desenvolvido em Java para auxiliar no gerenciamento de gastos condominiais, permitindo o controle de casas, despesas e pagamentos por meio de uma interface gráfica integrada a um banco de dados MySQL.

O projeto foi desenvolvido no contexto do Projeto Integrador do curso Técnico em Desenvolvimento de Sistemas do Senac.

Na Etapa 6, o sistema passou por um processo de refatoração com foco na separação de responsabilidades, organização da arquitetura, aplicação de princípios SOLID e melhoria da manutenção do código.

## 2. Tecnologias Utilizadas

- Java 17
- Java Swing
- Jakarta Persistence (JPA)
- EclipseLink
- MySQL
- Maven
- NetBeans
- IntelliJ IDEA
- Git e GitHub

## 3. Arquitetura do Projeto

O sistema foi organizado em camadas, buscando separar as responsabilidades de cada parte da aplicação:

| Pacote | Responsabilidade |
|---|---|
| `config` | Configurações da aplicação e conexão com o banco de dados. |
| `model` | Entidades que representam os dados do sistema. |
| `repository` | Classes DAO responsáveis pelas operações de persistência. |
| `service` | Regras de negócio e validações. |
| `view` | Interfaces gráficas desenvolvidas com Java Swing. |

Essa organização reduz o acoplamento entre as interfaces gráficas, as regras de negócio e a persistência dos dados, facilitando a manutenção e futuras evoluções do sistema.

## 4. Funcionalidades

- Autenticação administrativa.
- Cadastro, consulta, edição e exclusão de casas.
- Cadastro, consulta, edição e exclusão de despesas.
- Cadastro, consulta, edição e exclusão de pagamentos.
- Integração com banco de dados MySQL.
- Validação de dados e regras de negócio.
- Utilização de `BigDecimal` para representação de valores monetários.

## 5. Requisitos para Execução

Para executar o projeto, é necessário possuir:

- Java JDK 17 ou superior compatível com o projeto.
- Apache Maven.
- MySQL Server.
- NetBeans ou outra IDE compatível com projetos Maven.
- Banco de dados configurado conforme as definições da aplicação.

## 6. Configuração do Banco de Dados

Antes de executar o sistema, é necessário preparar o banco de dados MySQL.

1. Instale e inicie o MySQL Server.
2. Crie o banco de dados utilizado pelo projeto.
3. Execute o script SQL de criação das tabelas, caso esteja disponibilizado junto ao projeto.
4. Configure o usuário e a senha de acesso ao banco de dados.

**Nome do banco de dados:** `[PREENCHER COM O NOME CONFIGURADO NO PROJETO]`

**Script SQL:** `[INFORMAR O CAMINHO DO SCRIPT, SE DISPONÍVEL]`

As configurações de acesso ao banco são obtidas por meio de variáveis de ambiente, evitando armazenar credenciais diretamente no código-fonte.

## 7. Configuração das Variáveis de Ambiente

O SGGC utiliza variáveis de ambiente para armazenar as credenciais de acesso ao banco de dados e as credenciais administrativas.

As seguintes variáveis devem ser configuradas:

| Variável | Finalidade |
|---|---|
| `SGGC_DB_USER` | Usuário de acesso ao MySQL. |
| `SGGC_DB_PASSWORD` | Senha de acesso ao MySQL. |
| `SGGC_ADMIN_EMAIL` | E-mail do administrador. |
| `SGGC_ADMIN_PASSWORD` | Senha do administrador. |

### Configuração no Windows

Abra o Prompt de Comando (CMD) e execute os comandos abaixo, substituindo os valores de exemplo pelas credenciais do ambiente:

```cmd
setx SGGC_DB_USER "seu_usuario_mysql"
setx SGGC_DB_PASSWORD "sua_senha_mysql"
setx SGGC_ADMIN_EMAIL "admin@admin.com"
setx SGGC_ADMIN_PASSWORD "sua_senha_administrativa"
```

Após executar os comandos:

1. Feche o Prompt de Comando.
2. Feche e abra novamente a IDE, caso ela já esteja aberta.
3. Execute o projeto.

**Importante:** o comando `setx` grava as variáveis para os próximos processos iniciados no Windows. Portanto, é necessário reabrir o terminal e a IDE para que reconheçam as configurações.

As credenciais utilizadas em cada computador devem ser configuradas localmente e não devem ser publicadas no repositório.

## 8. Como Abrir e Executar o Projeto

1. Faça o download ou clone o repositório do projeto.
2. Abra o NetBeans.
3. Selecione a opção para abrir um projeto existente.
4. Localize a pasta do projeto SGGC.
5. Aguarde o Maven carregar as dependências.
6. Confira se o Java 17 está configurado como plataforma do projeto.
7. Verifique se o MySQL está em execução e se as variáveis de ambiente foram configuradas.
8. Execute a classe principal `Main`.

O projeto utiliza Maven para gerenciamento de dependências e compilação.

Para compilar pelo terminal, na pasta que contém o arquivo `pom.xml`, execute:

```bash
mvn clean compile
```

## 9. Execução dos Testes

O projeto possui uma rotina de testes acessível por meio da classe principal `Main`, utilizando o argumento `--test`.

Os testes contemplam:

- Validação de dados e regras de negócio.
- Persistência de despesas no banco de dados.
- Persistência de pagamentos no banco de dados.
- Inserção, consulta, atualização e exclusão de registros.
- Verificação de valores monetários utilizando `BigDecimal`.

### Como executar os testes pelo NetBeans

1. Localize a classe `Main`.
2. Abra as propriedades de execução do projeto.
3. Configure `--test` como argumento da aplicação.
4. Execute o projeto.
5. Verifique o resultado apresentado no console.

**Observação:** os testes que dependem de persistência exigem que o MySQL esteja em execução e que o banco de dados esteja corretamente configurado.

## 10. Princípios SOLID e Refatoração

Durante a Etapa 6, foram realizadas melhorias na organização do código e na separação de responsabilidades.

As principais mudanças foram:

- Separação das regras de negócio das interfaces gráficas.
- Criação de classes Service para centralizar validações e regras de negócio.
- Organização das operações de persistência em classes DAO.
- Centralização das configurações de persistência.
- Utilização de `BigDecimal` para valores monetários.
- Redução de responsabilidades concentradas nas classes de interface.

O princípio da Responsabilidade Única (SRP) recebeu atenção especial durante a refatoração. Os demais princípios SOLID foram analisados conforme sua aplicação e as possibilidades de evolução da arquitetura.

## 11. Repositórios

**Projeto original – Etapa 5:**

[SGGC – Projeto Desktop Original](https://github.com/CarlosBk201/SGGC)

**Projeto refatorado – Etapa 6:**

[SGGC – Projeto Refatorado](https://github.com/CarlosBk201/sggc-refatorado)

## 12. Desenvolvedor

Carlos Daniel

Projeto desenvolvido como parte do Projeto Integrador do curso Técnico em Desenvolvimento de Sistemas – Senac.
