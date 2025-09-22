# Projeto 4 com Spring Boot, JPA e MongoDB

Este projeto é uma evolução do projeto anterior, agora configurado para trabalhar com **dois bancos de dados simultaneamente**: **PostgreSQL** (relacional) para os dados principais e **MongoDB** (documental) para o armazenamento de logs.

Ele demonstra o uso de **Spring Data JPA** e **Spring Data MongoDB** em uma única aplicação Spring Boot, mostrando como gerenciar persistência híbrida.

### **Tecnologias Utilizadas**

* **Java 17**
* **Spring Boot 3.2.1**
* **Maven**
* **JPA / Hibernate**
* **PostgreSQL**
* **Spring Data MongoDB**
* **MongoDB**
* **Lombok**

### **Modelagem de Dados**

-   **PostgreSQL**: Armazena as entidades de negócio principais (`Cliente`, `Produto`, `Venda`, `ProdutoQuantidade`) com seus relacionamentos complexos.
-   **MongoDB**: Armazena a entidade `LogDeAcesso` de forma independente, utilizando o modelo de documento, ideal para dados semi-estruturados ou logs.

### **Estrutura do Projeto**

-   `src/main/java/com/luisjpa/domain`: Contém as entidades para ambos os bancos.
-   `src/main/java/com/luisjpa/repository/jpa`: Repositórios para o PostgreSQL.
-   `src/main/java/com/luisjpa/repository/mongo`: Repositórios para o MongoDB.
-   `src/main/resources/application.properties`: Configurações de conexão para ambos os bancos de dados.
-   `pom.xml`: Gerencia as dependências para JPA, PostgreSQL e MongoDB.

### **Como Executar o Projeto**

1.  **Configure os Bancos de Dados**:
    * Garanta que o PostgreSQL e o MongoDB (localmente ou via Docker) estejam em execução.
    * Crie os bancos de dados.
    * Atualize as credenciais no arquivo `application.properties`.

2.  **Execute a Aplicação**:
    ```bash
    mvn spring-boot:run
    ```

3.  **Execute os Testes Unitários**:
    ```bash
    mvn test
    ```

### **Versionamento**

Este projeto está pronto para ser versionado no GitHub. O `.gitignore` garante que arquivos desnecessários não sejam enviados.

## Contato

Para dúvidas ou sugestões, entre em contato:

*   **Gmail**: lh5818181@gmail.com
*   **GitHub (Profissional)**: [devhenriquejs](https://github.com/devhenriquejs)
*   **GitHub (Estudos)**: [lh5818181](https://github.com/lh5818181)
*   **LinkedIn**: [Luis Henrique Vieira de Oliveira](https://www.linkedin.com/in/luis-henrique-76245231a/)

