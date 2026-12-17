# Hermes Comercial PDV

O Hermes Comercial é um sistema de ponto de venda (PDV) desenvolvido em Java com interface gráfica Swing. O projeto utiliza Maven para gerenciamento de dependências e PostgreSQL para persistência dos dados.

## Funcionalidades

- Autenticação de usuários com permissões de acesso
- Cadastro e gerenciamento de usuários
- Cadastro de produtos e controle de estoque
- Frente de caixa para registro de vendas
- Controle de abertura, fechamento, sangria e suprimento do caixa
- Registro de itens, pagamentos e movimentos do caixa
- Emissão e salvamento de cupom fiscal
- Configuração de impressora não fiscal

## Tecnologias

- Java 23
- Swing
- Maven
- PostgreSQL
- JDBC
- Hibernate/JPA
- Log4j
- JUnit 5 e Mockito

## Credenciais de acesso

O banco de dados inicial contém os seguintes usuários:

| Perfil | Usuário | Senha |
| --- | --- | --- |
| Administrador | `admin` | `admin123` |
| Operador de caixa | `caixa` | `caixa123` |

## Execução

Antes de executar o sistema, configure o PostgreSQL e importe o arquivo `database_setup.sql`. As configurações de conexão ficam em `config.properties`.

```bash
mvn clean compile exec:java -Dexec.mainClass="com.br.hermescomercialnetbeans.PDVPrincipal"
```
