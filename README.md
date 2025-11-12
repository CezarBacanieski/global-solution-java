# 🌍 API Upskilling/Reskilling - O Futuro do Trabalho

[![Java](https://img.shields.io/badge/Java-17+-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2+-green.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue.svg)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue.svg)](https://www.apache.org/licenses/LICENSE-2.0)

## 📋 Sobre o Projeto

API RESTful desenvolvida como parte da **Global Solution 2025 - O Futuro do Trabalho** para a disciplina de Domain
Driven Design (Java) da FIAP.

### 🎯 Objetivo

Criar uma plataforma de **Upskilling/Reskilling** que prepare profissionais para as carreiras de 2030+, permitindo:

- ✅ Cadastro e gerenciamento de usuários (profissionais)
- ✅ Criação de trilhas de aprendizagem focadas em competências do futuro
- ✅ Gestão de competências tecnológicas e humanas
- ✅ Matrículas e acompanhamento de progresso dos usuários

### 🌱 Alinhamento com ODS (Objetivos de Desenvolvimento Sustentável)

- **ODS 4** - Educação de Qualidade: Promove acesso à educação continuada e qualificação profissional
- **ODS 8** - Trabalho Decente e Crescimento Econômico: Facilita a requalificação para empregos dignos
- **ODS 9** - Indústria, Inovação e Infraestrutura: Capacita profissionais em tecnologias emergentes
- **ODS 10** - Redução das Desigualdades: Democratiza o acesso ao aprendizado e desenvolvimento profissional

---

## 🚀 Tecnologias Utilizadas

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Data JPA**: Persistência de dados
- **MySQL**: 8.0+ (Banco de dados relacional)
- **Bean Validation**: Validação de dados
- **Lombok**: Redução de boilerplate
- **SpringDoc OpenAPI**: Documentação Swagger
- **Maven**: Gerenciamento de dependências

---

## 🏗️ Arquitetura

O projeto segue a arquitetura em camadas:

```
┌─────────────────┐
│   Controller    │  ← Recebe requisições HTTP
├─────────────────┤
│    Service      │  ← Regras de negócio
├─────────────────┤
│   Repository    │  ← Acesso a dados (JPA)
├─────────────────┤
│   Database      │  ← MySQL
└─────────────────┘
```

### 📦 Estrutura de Pacotes

```
globalsolution.upskillApi/
├── config/           # Configurações (Swagger)
├── controller/       # Controllers REST
├── dto/              # Data Transfer Objects
├── exception/        # Tratamento de exceções
├── model/            # Entidades JPA
├── repository/       # Repositórios Spring Data
└── service/          # Lógica de negócio
```

---

## 🗄️ Modelo de Dados

### Entidades Principais

1. **Usuario**: Profissionais cadastrados na plataforma
2. **Trilha**: Trilhas de aprendizagem
3. **Competencia**: Competências do futuro (IA, dados, soft skills)
4. **Matricula**: Inscrições de usuários em trilhas

### Relacionamentos

- `Usuario` N:M `Trilha` (através de `Matricula`)
- `Trilha` N:M `Competencia`

---

## ⚙️ Configuração e Execução

### Pré-requisitos

- Java 17 ou superior
- Maven 3.8+
- MySQL 8.0+
- Postman ou Insomnia (para testes)

### 1️⃣ Configurar Banco de Dados

Crie o banco de dados no MySQL:

```sql
CREATE
DATABASE upskill_db;
CREATE
USER 'upskill_user'@'localhost' IDENTIFIED BY 'Upskilljava2025@';
GRANT ALL PRIVILEGES ON upskill_db.* TO
'upskill_user'@'localhost';
FLUSH
PRIVILEGES;
```

### 2️⃣ Configurar Credenciais

Crie o arquivo `src/main/resources/application-secret.yaml` (não commitado):

```yaml
spring:
  datasource:
    username: upskill_user
    password: Upskilljava2025@
    url: jdbc:mysql://localhost:3306/upskill_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 3️⃣ Executar o Projeto

```bash
# Limpar e instalar dependências
mvn clean install

# Executar a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: **http://localhost:8080**

### 4️⃣ Acessar Documentação (Swagger)

Abra no navegador: **http://localhost:8080/swagger-ui.html**

---

## 📡 Endpoints da API

### 👤 Usuários (`/usuarios`)

| Método | Endpoint         | Descrição               |
|--------|------------------|-------------------------|
| GET    | `/usuarios`      | Lista todos os usuários |
| GET    | `/usuarios/{id}` | Busca usuário por ID    |
| POST   | `/usuarios`      | Cria novo usuário       |
| PUT    | `/usuarios/{id}` | Atualiza usuário        |
| DELETE | `/usuarios/{id}` | Remove usuário          |

**Exemplo JSON - Criar Usuário:**

```json
{
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "areaAtuacao": "Marketing",
  "nivelCarreira": "Pleno"
}
```

---

### 🎓 Trilhas (`/trilhas`)

| Método | Endpoint        | Descrição              |
|--------|-----------------|------------------------|
| GET    | `/trilhas`      | Lista todas as trilhas |
| GET    | `/trilhas/{id}` | Busca trilha por ID    |
| POST   | `/trilhas`      | Cria nova trilha       |
| PUT    | `/trilhas/{id}` | Atualiza trilha        |
| DELETE | `/trilhas/{id}` | Remove trilha          |

**Exemplo JSON - Criar Trilha:**

```json
{
  "nome": "Inteligência Artificial na Prática",
  "descricao": "Aprenda IA aplicada ao dia a dia corporativo",
  "nivel": "INTERMEDIARIO",
  "cargaHoraria": 60,
  "focoPrincipal": "IA Generativa",
  "competenciasIds": [
    1,
    2
  ]
}
```

**Níveis válidos:** `INICIANTE`, `INTERMEDIARIO`, `AVANCADO`

---

### 📝 Matrículas (`/matriculas`)

| Método | Endpoint                          | Descrição                      |
|--------|-----------------------------------|--------------------------------|
| GET    | `/matriculas`                     | Lista todas as matrículas      |
| GET    | `/matriculas/{id}`                | Busca matrícula por ID         |
| GET    | `/matriculas/usuario/{usuarioId}` | Lista matrículas de um usuário |
| GET    | `/matriculas/trilha/{trilhaId}`   | Lista matrículas de uma trilha |
| GET    | `/matriculas/status/{status}`     | Lista matrículas por status    |
| POST   | `/matriculas`                     | Cria nova matrícula            |
| PUT    | `/matriculas/{id}`                | Atualiza matrícula             |
| DELETE | `/matriculas/{id}`                | Remove matrícula               |

**Exemplo JSON - Criar Matrícula:**

```json
{
  "usuarioId": 1,
  "trilhaId": 1,
  "status": "ATIVA"
}
```

**Status válidos:** `ATIVA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`, `TRANCADA`

---

## ✅ Validações Implementadas

### Usuário

- Nome: obrigatório, máx. 100 caracteres
- Email: obrigatório, formato válido, único
- Área de Atuação: máx. 100 caracteres
- Nível de Carreira: máx. 50 caracteres

### Trilha

- Nome: obrigatório, máx. 150 caracteres
- Nível: obrigatório (INICIANTE, INTERMEDIARIO, AVANCADO)
- Carga Horária: obrigatória, valor positivo

### Matrícula

- Usuario ID: obrigatório
- Trilha ID: obrigatório
- Status: obrigatório

---

## 🔍 Dados Iniciais (Seeds)

O banco é populado automaticamente com dados de exemplo:

- 4 Competências pré-cadastradas (IA, Análise de Dados, Empatia, Colaboração Remota)
- 1 Trilha de exemplo
- 1 Usuário de teste
- 1 Matrícula de exemplo

---

## 🛡️ Tratamento de Erros

A API retorna respostas padronizadas para erros:

### Status HTTP utilizados:

- `200 OK` - Sucesso
- `201 Created` - Recurso criado
- `204 No Content` - Exclusão bem-sucedida
- `400 Bad Request` - Erro de validação
- `404 Not Found` - Recurso não encontrado
- `422 Unprocessable Entity` - Erro de integridade de dados
- `500 Internal Server Error` - Erro no servidor

**Exemplo de resposta de erro:**

```json
{
  "timestamp": "2025-11-12T14:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Usuário não encontrado com id: 99",
  "path": "/usuarios/99"
}
```

---

## 📝 Testes

### Testando com cURL

**Criar usuário:**

```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "email": "joao@email.com",
    "areaAtuacao": "TI",
    "nivelCarreira": "Junior"
  }'
```

**Listar trilhas:**

```bash
curl http://localhost:8080/trilhas
```

**Criar matrícula:**

```bash
curl -X POST http://localhost:8080/matriculas \
  -H "Content-Type: application/json" \
  -d '{
    "usuarioId": 1,
    "trilhaId": 1,
    "status": "ATIVA"
  }'
```

---

## 👥 Integrantes do Grupo

- **Nome**: [Milton Cezar Bacanieski] - **RM**: [555206]
- **Nome**: [Vitor Bebiano Mulford] - **RM**: [555026]
- **Nome**: [Victorio Basteli] - **RM**: [RM 554723]





**Desenvolvido com ❤️ para a Global Solution 2025 - O Futuro do Trabalho**