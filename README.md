# 🩺 Sistema de Agendamento para Clínica

API REST desenvolvida em **Spring Boot 3.5.7** para gerenciamento de clientes e agendamentos, com **segurança JWT**, **criptografia de senhas em BCrypt** e documentação interativa via **Swagger UI**.

---

## 🚀 Funcionalidades
- Registro e login de usuários com geração de **token JWT**
- Criação automática de usuário **admin** ao iniciar a aplicação
- Criptografia de senhas com **BCrypt**
- Endpoints protegidos por **Spring Security**
- Gestão de **clientes** e **agendamentos**
- Documentação interativa com **Swagger UI**

---

## 🛠️ Tecnologias utilizadas
- **Java 17**
- **Spring Boot 3.5.7**
- **Spring Security**
- **Spring Data JPA**
- **JWT (jjwt 0.11.5)**
- **MySQL**
- **Swagger/OpenAPI (springdoc 2.8.5)**

---

## ⚙️ Configuração do projeto

### Pré-requisitos
- Java 17+
- Gradle
- MySQL

### Configuração do banco
No arquivo `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/agenda
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```
------

## ▶️ Executando a aplicação

```
./gradlew bootRun

```

------

## 🔑 Autenticação JWT

### Registro

`POST /auth/register`

```
{
  "username": "user",
  "password": "123456"
}

```

### Login

`POST /auth/login`

```
{
  "username": "user",
  "password": "123456"
}

```

➡️ Resposta:

```
{
  "token": "Bearer eyJhbGciOiJIUzI1NiJ9..."
}

```

Use o token no header:

```
Authorization: Bearer <token>

```

------

## 📖 Documentação Swagger

Acesse:

```
http://localhost:8080/swagger-ui.html

```

Clique em **Authorize** e cole o token JWT para testar endpoints protegidos.

------

## 📂 Estrutura de pacotes

```
br.com.estudosjava2.agenda
 ├── config        # Configurações de segurança
 ├── controller    # Endpoints REST
 ├── dto           # Objetos de transferência de dados
 ├── security      # JWT e filtros
 ├── service       # Regras de negócio
 └── model         # Entidades JPA

```

------

## ✅ Endpoints principais

- `POST /auth/register` → Registrar usuário
- `POST /auth/login` → Login e geração de token
- `GET /clientes` → Listar clientes
- `POST /clientes` → Criar cliente
- `GET /agendamentos` → Listar agendamentos
- `POST /agendamentos` → Criar agendamento
- `DELETE /agendamentos/{id}` → Cancelar agendamento

------

## 👨‍💻 Autor

Projeto desenvolvido por **Sérgio** como estudo de **Spring Boot + JWT + Swagger**.