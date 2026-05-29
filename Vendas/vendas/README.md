# Projeto Vendas - API Spring Boot

Este é o projeto de gestão de Vendas (compras e produtos) desenvolvido com Java 17 e Spring Boot. O projeto expõe uma API RESTful completa e documentada, que utiliza um banco de dados PostgreSQL.

## Tecnologias Utilizadas
* Java 17
* Spring Boot 3.2.5
* Spring Data JPA
* PostgreSQL
* Swagger/OpenAPI (springdoc-openapi)

## Como rodar o projeto localmente

Para rodar este projeto com sucesso, você precisará configurar a conexão com o banco de dados. Utilizamos o arquivo `.env` para proteger suas credenciais e impedir que senhas vazem no GitHub.

### 1. Configurando o Banco de Dados
Siga os passos abaixo:

1. Na raiz do projeto, você encontrará o arquivo `.env.example`.
2. Faça uma cópia dele e renomeie-a para apenas `.env` na raiz do projeto (mesma pasta onde está o arquivo `pom.xml`). 
   *Observação: O arquivo `.env` já está no seu `.gitignore`, portanto, fique tranquilo pois ele não será enviado para o GitHub.*
3. Dentro do seu arquivo `.env`, coloque a sua string de conexão fornecida pelo **Neon.tech** (ou qualquer PostgreSQL da sua preferência), por exemplo:
   ```env
   DB_URL=jdbc:postgresql://<SEU-HOST>:<PORTA>/<SEU-BANCO>?sslmode=require
   DB_USERNAME=<SEU-USUARIO>
   DB_PASSWORD=<SUA-SENHA>
   ```

### 2. Rodando a Aplicação
O Hibernate está configurado como `update` (`spring.jpa.hibernate.ddl-auto=update`), o que significa que todas as tabelas (Bairro, Cliente, Produto, Compra, etc.) serão criadas automaticamente no seu banco de dados na primeira execução.

Para iniciar, você pode abrir o projeto na sua IDE favorita (VS Code, IntelliJ, Eclipse) e rodar a classe principal, ou rodar o comando:
```bash
./mvnw spring-boot:run
```

### 3. Acessando a Documentação da API
Após a aplicação iniciar com sucesso, você pode testar e ver todos os endpoints RESTful através da interface visual do Swagger:

👉 **Acesse no navegador:** [http://localhost:8090/swagger-ui/index.html](http://localhost:8090/swagger-ui/index.html)
