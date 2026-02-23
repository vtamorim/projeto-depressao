obs: talvez n funcione por causa do path, ent se quiser entrar diretamente na pasta do api, seria cool.

# 📌 Task API

API simples para gerenciamento de tarefas usando Spring Boot.

---

## ▶️ Como executar o projeto

Entre na pasta `api` antes de rodar:

```bash
cd api
```

Depois execute:

### Maven

```bash
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

### Gradle

```bash
./gradlew bootRun
```

---

## 🌐 Base URL

```
http://localhost:8080
```

---

## 📡 Endpoints

### ✅ GET - Listar tarefas

```bash
curl http://localhost:8080/tasks
```

---

### ➕ POST - Criar tarefa

```bash
curl -X POST http://localhost:8080/tasks \
-H "Content-Type: text/plain" \
-d "Estudar Java"
```

---

### ❌ DELETE - Remover todas as tarefas

```bash
curl -X DELETE http://localhost:8080/tasks
```

---

## 🔄 Fluxo rápido de teste

```bash
curl -X POST http://localhost:8080/tasks -H "Content-Type: text/plain" -d "Estudar Java"
curl http://localhost:8080/tasks
curl -X DELETE http://localhost:8080/tasks
curl http://localhost:8080/tasks
```
