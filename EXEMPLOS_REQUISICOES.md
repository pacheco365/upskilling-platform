# Exemplos de Requisições - API Upskilling Platform

Este documento contém exemplos práticos de todas as requisições disponíveis na API.

## Base URL
```
http://localhost:8080
```

---

## 🔵 Usuários - `/api/usuarios`

### 1. Listar Todos os Usuários
```http
GET http://localhost:8080/api/usuarios
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/usuarios
```

---

### 2. Buscar Usuário por ID
```http
GET http://localhost:8080/api/usuarios/1
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/usuarios/1
```

---

### 3. Criar Novo Usuário
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nome": "João Pedro Santos",
  "email": "joao.santos@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "areaInteresse": "TECNOLOGIA",
  "nivelExperiencia": "INICIANTE",
  "objetivoAprendizagem": "Migrar para área de desenvolvimento de software"
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Pedro Santos",
    "email": "joao.santos@email.com",
    "cpf": "123.456.789-00",
    "telefone": "(11) 98765-4321",
    "areaInteresse": "TECNOLOGIA",
    "nivelExperiencia": "INICIANTE",
    "objetivoAprendizagem": "Migrar para área de desenvolvimento de software"
  }'
```

---

### 4. Atualizar Usuário
```http
PUT http://localhost:8080/api/usuarios/1
Content-Type: application/json

{
  "nome": "Ana Silva Souza",
  "email": "ana.silva@email.com",
  "cpf": "111.222.333-44",
  "telefone": "(11) 98765-4321",
  "areaInteresse": "DADOS",
  "nivelExperiencia": "INTERMEDIÁRIO",
  "objetivoAprendizagem": "Especialização em Ciência de Dados"
}
```

**cURL:**
```bash
curl -X PUT http://localhost:8080/api/usuarios/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Ana Silva Souza",
    "email": "ana.silva@email.com",
    "cpf": "111.222.333-44",
    "telefone": "(11) 98765-4321",
    "areaInteresse": "DADOS",
    "nivelExperiencia": "INTERMEDIÁRIO",
    "objetivoAprendizagem": "Especialização em Ciência de Dados"
  }'
```

---

### 5. Deletar Usuário
```http
DELETE http://localhost:8080/api/usuarios/5
```

**cURL:**
```bash
curl -X DELETE http://localhost:8080/api/usuarios/5
```

---

### 6. Listar Usuários Ativos
```http
GET http://localhost:8080/api/usuarios/ativos
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/usuarios/ativos
```

---

### 7. Buscar por Área de Interesse
```http
GET http://localhost:8080/api/usuarios/area/TECNOLOGIA
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/usuarios/area/TECNOLOGIA
```

---

## 🟢 Trilhas - `/api/trilhas`

### 1. Listar Todas as Trilhas
```http
GET http://localhost:8080/api/trilhas
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/trilhas
```

---

### 2. Buscar Trilha por ID
```http
GET http://localhost:8080/api/trilhas/1
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/trilhas/1
```

---

### 3. Criar Nova Trilha
```http
POST http://localhost:8080/api/trilhas
Content-Type: application/json

{
  "titulo": "JavaScript Fullstack Moderno",
  "descricao": "Aprenda JavaScript do zero até desenvolvimento fullstack com Node.js, React e banco de dados. Prepare-se para o mercado de trabalho com projetos práticos.",
  "categoria": "TECNOLOGIA",
  "nivelDificuldade": "INICIANTE",
  "cargaHoraria": 120,
  "odsRelacionado": "ODS 8 - Trabalho Decente",
  "certificadoDisponivel": true
}
```

**cURL:**
```bash
curl -X POST http://localhost:8080/api/trilhas \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "JavaScript Fullstack Moderno",
    "descricao": "Aprenda JavaScript do zero até desenvolvimento fullstack com Node.js, React e banco de dados.",
    "categoria": "TECNOLOGIA",
    "nivelDificuldade": "INICIANTE",
    "cargaHoraria": 120,
    "odsRelacionado": "ODS 8 - Trabalho Decente",
    "certificadoDisponivel": true
  }'
```

---

### 4. Atualizar Trilha
```http
PUT http://localhost:8080/api/trilhas/1
Content-Type: application/json

{
  "titulo": "Fundamentos de IA e Machine Learning",
  "descricao": "Aprenda os conceitos fundamentais de Inteligência Artificial, Machine Learning e Deep Learning. Inclui projetos práticos com Python.",
  "categoria": "TECNOLOGIA",
  "nivelDificuldade": "INTERMEDIÁRIO",
  "cargaHoraria": 80,
  "odsRelacionado": "ODS 4 - Educação de Qualidade",
  "certificadoDisponivel": true
}
```

**cURL:**
```bash
curl -X PUT http://localhost:8080/api/trilhas/1 \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Fundamentos de IA e Machine Learning",
    "descricao": "Aprenda os conceitos fundamentais de IA com projetos práticos.",
    "categoria": "TECNOLOGIA",
    "nivelDificuldade": "INTERMEDIÁRIO",
    "cargaHoraria": 80,
    "odsRelacionado": "ODS 4 - Educação de Qualidade",
    "certificadoDisponivel": true
  }'
```

---

### 5. Deletar Trilha
```http
DELETE http://localhost:8080/api/trilhas/8
```

**cURL:**
```bash
curl -X DELETE http://localhost:8080/api/trilhas/8
```

---

### 6. Listar Trilhas Ativas
```http
GET http://localhost:8080/api/trilhas/ativas
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/trilhas/ativas
```

---

### 7. Buscar por Categoria
```http
GET http://localhost:8080/api/trilhas/categoria/TECNOLOGIA
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/trilhas/categoria/TECNOLOGIA
```

---

### 8. Buscar por Nível
```http
GET http://localhost:8080/api/trilhas/nivel/INICIANTE
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/trilhas/nivel/INICIANTE
```

**Níveis válidos:**
- `INICIANTE`
- `INTERMEDIÁRIO` ou `INTERMEDIARIO`
- `AVANÇADO` ou `AVANCADO`

---

### 9. Listar Trilhas Mais Populares
```http
GET http://localhost:8080/api/trilhas/populares
```

**cURL:**
```bash
curl -X GET http://localhost:8080/api/trilhas/populares
```

---

## ❌ Exemplos de Respostas de Erro

### Erro de Validação (400 Bad Request)
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nome": "Jo",
  "email": "email-invalido",
  "cpf": "12345"
}
```

**Resposta:**
```json
{
  "timestamp": "2025-11-21T23:45:00",
  "status": 400,
  "error": "Erro de Validação",
  "mensagem": "Dados inválidos fornecidos",
  "erros": {
    "nome": "Nome deve ter entre 3 e 100 caracteres",
    "email": "Email deve ser válido",
    "cpf": "CPF deve estar no formato XXX.XXX.XXX-XX"
  }
}
```

---

### Recurso Não Encontrado (404 Not Found)
```http
GET http://localhost:8080/api/usuarios/999
```

**Resposta:**
```json
{
  "timestamp": "2025-11-21T23:45:00",
  "status": 404,
  "error": "Usuário Não Encontrado",
  "mensagem": "Usuário não encontrado com ID: 999"
}
```

---

### Recurso Duplicado (409 Conflict)
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nome": "Teste",
  "email": "ana.silva@email.com",  // Email já existe
  "cpf": "999.999.999-99",
  "telefone": "(11) 99999-9999"
}
```

**Resposta:**
```json
{
  "timestamp": "2025-11-21T23:45:00",
  "status": 409,
  "error": "Recurso Já Existe",
  "mensagem": "Já existe um usuário com o email: ana.silva@email.com"
}
```

---

## 🧪 Teste Rápido Completo

Execute em sequência para testar todo o fluxo:

```bash
# 1. Listar usuários iniciais
curl http://localhost:8080/api/usuarios

# 2. Criar novo usuário
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome":"Maria Oliveira","email":"maria@email.com","cpf":"999.888.777-66","telefone":"(11)99999-9999","areaInteresse":"TECNOLOGIA","nivelExperiencia":"INICIANTE","objetivoAprendizagem":"Aprender programação"}'

# 3. Buscar o usuário criado (substitua o ID se necessário)
curl http://localhost:8080/api/usuarios/6

# 4. Listar todas as trilhas
curl http://localhost:8080/api/trilhas

# 5. Buscar trilhas de tecnologia
curl http://localhost:8080/api/trilhas/categoria/TECNOLOGIA

# 6. Criar nova trilha
curl -X POST http://localhost:8080/api/trilhas \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Python Básico","descricao":"Curso introdutório de Python","categoria":"TECNOLOGIA","nivelDificuldade":"INICIANTE","cargaHoraria":40,"odsRelacionado":"ODS 4","certificadoDisponivel":true}'

# 7. Listar trilhas populares
curl http://localhost:8080/api/trilhas/populares
```

---

## 📊 Categorias e Valores Válidos

### Categorias de Trilha
- `TECNOLOGIA`
- `SOFT_SKILLS`
- `GESTÃO` ou `GESTAO`

### Níveis de Experiência
- `INICIANTE`
- `INTERMEDIÁRIO` ou `INTERMEDIARIO`
- `AVANÇADO` ou `AVANCADO`

### Tipos de Competência
- `HARD_SKILL`
- `SOFT_SKILL`

### Status de Matrícula
- `EM_ANDAMENTO`
- `CONCLUÍDO` ou `CONCLUIDO`
- `CANCELADO`

---

## 🎯 Dados Pré-cadastrados (Seeds)

### Usuários
- Ana Silva (ID: 1) - ana.silva@email.com
- Carlos Mendes (ID: 2) - carlos.mendes@email.com
- Beatriz Costa (ID: 3) - beatriz.costa@email.com
- Diego Oliveira (ID: 4) - diego.oliveira@email.com
- Fernanda Santos (ID: 5) - fernanda.santos@email.com

### Trilhas
1. Fundamentos de Inteligência Artificial
2. Análise de Dados para Negócios
3. Cloud Computing e DevOps
4. Cibersegurança Essencial
5. Design Thinking e Inovação
6. Liderança no Mundo Digital
7. Transformação Digital para Gestores
8. Automação e Futuro do Trabalho

---

**Desenvolvido para Global Solution 2025 - FIAP**
