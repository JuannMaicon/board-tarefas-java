# Board de Tarefas com Java (Spring Boot)

Projeto prático para o desafio **"Criando seu Board de Tarefas com Java"** (DIO).  
Back-end em Spring Boot + JPA/Hibernate, **migrations com Flyway**, banco **H2** (file mode) e **UI mínima** (HTML/JS) integrada via REST.

## ✨ Funcionalidades
- CRUD de tarefas com título, descrição, prioridade, status e prazo
- Colunas **TODO → DOING → DONE** com ação de mover
- Busca/filtragem por status e paginação (API)
- **Camadas**: Controller → Service → Repository (DAO) → Entity
- **DTOs** para entrada/saída
- **Tratamento global de erros** (ControllerAdvice)
- **Migrations Flyway** (`V1__init.sql`, `V2__sample_data.sql`)
- **H2 Console** em `/h2-console`

## 🧰 Stack
- Java 17
- Spring Boot 3 (Web, JPA, Validation)
- Flyway
- H2 Database
- Maven

## 🚀 Como rodar
```bash
# 1) Build/execução
./mvnw spring-boot:run   # Linux/Mac
mvnw.cmd spring-boot:run # Windows

# Ou:
mvn clean package
java -jar target/board-tarefas-java-1.0.0.jar
```

Acesse a UI: **http://localhost:8080**  
API base: **http://localhost:8080/api/tasks**

## 🗂️ Estrutura
```
src
 ├─ main
 │   ├─ java/com/juan/board
 │   │    ├─ controller   # REST
 │   │    ├─ domain       # Entities + Enums
 │   │    ├─ dto          # DTOs
 │   │    ├─ exception    # Handler & erros
 │   │    ├─ mapper       # Mapeamento DTO
 │   │    ├─ repository   # DAO (Spring Data)
 │   │    └─ service      # Regras de negócio
 │   └─ resources
 │        ├─ static       # UI (index.html, app.js, styles.css)
 │        ├─ db/migration # Flyway
 │        └─ application.properties
 └─ test (opcional)
```

## 🔁 Endpoints principais
- `GET /api/tasks?status=TODO|DOING|DONE&q=texto&dueFrom=YYYY-MM-DD&dueTo=YYYY-MM-DD&page=0&size=20`
- `GET /api/tasks/<built-in function id>`
- `POST /api/tasks` (body: `CreateTaskRequest`)
- `PUT /api/tasks/<built-in function id>` (body: `UpdateTaskRequest`)
- `PATCH /api/tasks/<built-in function id>/move?to=TODO|DOING|DONE`
- `DELETE /api/tasks/<built-in function id>`

> Repositório de referência: https://github.com/digitalinnovationone/board (apenas como estudo).




