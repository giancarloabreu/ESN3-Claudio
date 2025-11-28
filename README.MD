📌 Projeto: Tela de Login em Java (Spring Boot + JDK 17)

Este é um projeto básico de autenticação utilizando Spring Boot com JDK 17, contendo uma API simples de login com validação de usuário e senha.

🚀 Tecnologias utilizadas

Java 17

Spring Boot 3+

Spring Web

Spring Security

Spring Data JPA



Maven

📂 Estrutura do Projeto
src/main/java/com.example.universidadeESN3

├── client/           → Classes para integração externa  
├── controller/       → Endpoints REST (ex.: LoginController)  
├── dto/              → Objetos para transferência de dados (LoginRequest, UserDTO...)  
├── entity/           → Entidades JPA (User, Role)  
├── exception/        → Classes de exceções personalizadas  
├── repository/       → Interfaces que acessam o banco (UserRepository)  
├── security/         → Configurações de autenticação e autorização (SecurityConfig)  
├── service/          → Regras de negócio (UserService, AuthService)  
└── UniversidadeEsn3Application → Classe principal

🔐 Funcionalidades

Login com usuário e senha.

Verificação de usuário no banco (H2).

Retorno de status de sucesso ou falha.

Endpoints protegidos com Spring Security.

▶️ Como executar

Certifique-se de ter o JDK 17 instalado:

java -version


Rode o projeto com Maven:

mvn spring-boot:run


A aplicação iniciará em:

http://localhost:8080

🔗 Endpoints principais  
✔️ Login

POST /login

Exemplo de JSON:

{  
"username": "guilheremecaua",  
"password": "123456"  
}

🗄️ Banco de dados (H2)

Acesse o console H2:

http://localhost:8080/h2-console


Configuração padrão:

JDBC URL: jdbc:h2:mem:testdb

User: sa

Password: (vazio)

📦 Gerando o JAR  
mvn clean package


O arquivo será criado em:

target/login-0.0.1-SNAPSHOT.jar


Para executar:

java -jar target/login-0.0.1-SNAPSHOT.jar
