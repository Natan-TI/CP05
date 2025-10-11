# 🛡️ Auto-Escola API — Checkpoint 5 (Autenticação & Autorização)

API REST em **Spring Boot 3** para gerenciar **Instrutores** e **Alunos** de uma auto-escola com **autenticação JWT** e **controle de acesso por roles**.  
Esta entrega cobre o **login com geração de token**, **CRUD protegido**, e **perfis de usuário (ADMIN/USER)**.

> **Stack**: Java 21, Spring Boot (Web, Security, Validation, JPA, DevTools), Flyway, MySQL 8, Lombok, Maven, JWT (Auth0).

---

## 🚀 Como executar

### ✅ Pré-requisitos
- **JDK 21+**
- **Maven 3.9+**
- **MySQL 8** (pode ser via Docker)

### 🐳 Subir MySQL com Docker
```bash
docker run --name mysql-autoescola   -e MYSQL_ROOT_PASSWORD=fiap   -e MYSQL_DATABASE=spring_boot_project   -p 3306:3306 -d mysql:8
```

---

### ⚙️ Configuração (`src/main/resources/application.properties`)
```properties
spring.datasource.url=jdbc:mysql://127.0.0.1:3306/spring_boot_project?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8
spring.datasource.username=root
spring.datasource.password=fiap

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration

api.security.token.secret=meusecretotoken123
```

---

### ▶️ Rodar a aplicação
```bash
mvn clean package
mvn spring-boot:run
# ou
java -jar target/*SNAPSHOT.jar
```

---

## 🗃️ Migrações (Flyway)

Pasta: `src/main/resources/db/migration`

- `V1__create-table-instrutores.sql`
- `V2__create-table-alunos.sql`
- `V3__create-table-usuarios.sql`  
- `V4__alter-table-endereco.sql`  
- `V5__insert-admin.sql` *(opcional, se quiser inserir admin padrão)*  

> Flyway garante consistência do schema entre ambiente local e Docker.

---

## 🔐 Autenticação JWT

### **POST /login**
Autentica um usuário e retorna o token JWT.

**Body JSON:**
```json
{
  "email": "admin@email.com",
  "senha": "12345678"
}
```

✅ **Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIs..."
}
```

Use este token nos demais endpoints protegidos:

```
Authorization: Bearer <seu_token_aqui>
```

---

## 🔑 Perfis de usuário (Roles)

| Role | Acesso |
|------|---------|
| **ADMIN** | Pode criar e gerenciar usuários, alunos e instrutores |
| **USER**  | Pode apenas consultar e cadastrar alunos/instrutores |

> O usuário padrão (`DevUserLoader`) é criado automaticamente ao iniciar:
> - **E-mail:** `admin@email.com`  
> - **Senha:** `12345678`  
> - **Role:** `ADMIN`

---

## 🔗 Endpoints

Base URL: `http://localhost:8080`

---

### 👤 **Autenticação**
| Método | Endpoint | Acesso | Descrição |
|---------|-----------|---------|------------|
| `POST` | `/login` | Público | Gera token JWT |

---

### 🧑‍🎓 **Alunos**
| Método | Endpoint | Acesso | Descrição |
|---------|-----------|---------|------------|
| `POST` | `/alunos` | Autenticado | Cadastra aluno |
| `GET` | `/alunos` | Autenticado | Lista alunos (paginado) |
| `GET` | `/alunos/{id}` | Autenticado | Busca aluno por ID |
| `PUT` | `/alunos/{id}` | Autenticado | Atualiza aluno |
| `DELETE` | `/alunos/{id}` | Autenticado | Remove aluno |

**Exemplo – POST /alunos**
```bash
curl -X POST http://localhost:8080/alunos -H "Authorization: Bearer <token>" -H "Content-Type: application/json" -d '{
  "nome":"João da Silva",
  "email":"joao@exemplo.com",
  "telefone":"11999999999",
  "cpf":"12345678900",
  "endereco":{
    "logradouro":"Rua X","numero":"10",
    "bairro":"Centro","cidade":"São Paulo",
    "uf":"SP","cep":"01000000"
  }
}'
```

---

### 🚗 **Instrutores**
| Método | Endpoint | Acesso | Descrição |
|---------|-----------|---------|------------|
| `POST` | `/instrutores` | Autenticado | Cadastra instrutor |
| `GET` | `/instrutores` | Autenticado | Lista instrutores (paginado) |

---

### ⚙️ **Administração**
| Método | Endpoint | Acesso | Descrição |
|---------|-----------|---------|------------|
| `GET` | `/admin/users` | ADMIN | Lista todos os usuários |
| `POST` | `/admin/users` | ADMIN | Cria novo usuário |
| `PUT` | `/admin/users/{id}/role` | ADMIN | Atualiza role do usuário |
| `PUT` | `/admin/users/{id}/password` | ADMIN | Atualiza senha de usuário |

---

### 🧾 **Exemplo de uso com Postman**

1. Faça `POST /login` e copie o token.  
2. Em qualquer requisição protegida, adicione o header:
   ```
   Authorization: Bearer eyJhbGciOiJIUzI1NiIs...
   ```
3. Teste os endpoints de `/alunos` e `/admin/users`.

---

## 🧠 Lógica de segurança

- JWT validado em cada requisição pelo `SecurityFilter`
- Token decodificado via `TokenService`
- Usuário e roles carregados do banco (`UsuarioRepository`)
- Controle de rotas via `SecurityConfigurations`:
  - `/login` → público  
  - `/admin/**` → ADMIN  
  - demais → autenticado  

---

## 📦 Payloads (DTOs)

### `Endereco`
```json
{
  "logradouro": "Rua X",
  "numero": "123",
  "bairro": "Centro",
  "cidade": "São Paulo",
  "uf": "SP",
  "cep": "01000000"
}
```

---

## 🧰 Tecnologias

- **Spring Boot 3.5.4**
- **Spring Web**, **Spring Data JPA**, **Spring Security**
- **Flyway** — migração de schema
- **MySQL 8**
- **JWT (Auth0 Java JWT)**
- **Lombok**, **Maven**, **DevTools**

---

## 🧯 Troubleshooting

- **403 Forbidden**
  - Verifique se o header `Authorization` está no formato correto.
  - Confirme se o token não expirou (expira em 2h).
  - Roles precisam ser `"ROLE_ADMIN"` / `"ROLE_USER"` no banco.

- **Erro de schema Flyway**
  - Execute `mvn flyway:repair` e depois `mvn flyway:migrate`.

- **Erro ao conectar no banco**
  - Confirme `spring.datasource.url` e porta do MySQL (3306).

---

## 👥 Integrantes
- Enzo Luiz Goulart - RM99666  
- Gustavo Henrique Santos Bonfim - RM98864  
- Kayky Paschoal Ribeiro - RM99929  
- Lucas Yuji Farias Umada - RM99757  
- **Natan Eguchi dos Santos - RM98720**
