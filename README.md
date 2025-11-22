# Plataforma de Upskilling/Reskilling - O Futuro do Trabalho

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)
![Maven](https://img.shields.io/badge/Maven-3.8+-blue)
![H2](https://img.shields.io/badge/Database-H2-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📋 Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Problema e Solução](#problema-e-solução)
- [ODS Relacionados](#ods-relacionados)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura](#arquitetura)
- [Modelo de Dados](#modelo-de-dados)
- [Requisitos](#requisitos)
- [Instalação e Execução](#instalação-e-execução)
- [Endpoints da API](#endpoints-da-api)
- [Exemplos de Uso](#exemplos-de-uso)
- [Testes](#testes)
- [Autores](#autores)

---

## 🎯 Sobre o Projeto

**Global Solution 2025 - O Futuro do Trabalho**

Esta é uma API RESTful desenvolvida em **Java com Spring Boot** para uma plataforma de **Upskilling e Reskilling** voltada ao futuro do trabalho. A plataforma ajuda profissionais a se prepararem para as carreiras de 2030+, oferecendo trilhas de aprendizagem focadas em competências tecnológicas e humanas essenciais.

### Contexto

O futuro do trabalho está sendo transformado por:
- **Inteligência Artificial e Automação**
- **Análise de Dados e Big Data**
- **Cloud Computing e Infraestrutura Digital**
- **Trabalho Remoto e Híbrido**
- **Novas Competências Humanas (Soft Skills)**

Cresce a necessidade de:
- **Reskilling**: Requalificação de profissionais em risco de automação
- **Upskilling**: Aperfeiçoamento contínuo para acompanhar o mercado
- **Educação Permanente**: Aprendizagem ao longo da vida

---

## 🚀 Problema e Solução

### **Problema**
Milhões de profissionais enfrentam o risco de obsolescência devido à rápida transformação tecnológica. Faltam plataformas acessíveis e estruturadas que conectem pessoas a trilhas de aprendizagem alinhadas às competências do futuro.

### **Solução**
Uma plataforma digital que:
- ✅ Permite cadastro de usuários interessados em upskilling/reskilling
- ✅ Oferece trilhas de aprendizagem organizadas por competências do futuro
- ✅ Conecta usuários a trilhas adequadas ao seu nível e objetivo
- ✅ Acompanha progresso e certificação
- ✅ Promove acesso democrático à educação de qualidade

---

## 🌍 ODS Relacionados

Este projeto está alinhado aos **Objetivos de Desenvolvimento Sustentável** da ONU:

| ODS | Descrição | Como o Projeto Contribui |
|-----|-----------|--------------------------|
| **ODS 4** | Educação de Qualidade | Oferece trilhas de aprendizagem acessíveis e estruturadas |
| **ODS 8** | Trabalho Decente e Crescimento Econômico | Capacita profissionais para empregos de qualidade |
| **ODS 9** | Indústria, Inovação e Infraestrutura | Fomenta competências em tecnologia e inovação |
| **ODS 10** | Redução das Desigualdades | Democratiza acesso à educação profissionalizante |

---

## 🛠️ Tecnologias Utilizadas

### **Backend**
- **Java 17** - Linguagem de programação
- **Spring Boot 3.2.0** - Framework para aplicações Java
- **Spring Data JPA** - Persistência de dados
- **Spring Validation** - Validação de dados (Bean Validation)
- **Hibernate** - ORM (Object-Relational Mapping)

### **Banco de Dados**
- **H2 Database** - Banco relacional em memória (desenvolvimento)
- **MySQL** - Suporte opcional para produção

### **Ferramentas**
- **Maven** - Gerenciador de dependências
- **Lombok** - Redução de boilerplate code
- **SLF4J** - Logging

---

## 🏗️ Arquitetura

O projeto segue a **arquitetura em camadas** com separação de responsabilidades:

```
┌─────────────────────────────────────┐
│         Controller Layer            │  ← Recebe requisições HTTP
│   (UsuarioController, TrilhaController)
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│          Service Layer              │  ← Regras de negócio
│   (UsuarioService, TrilhaService)
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│        Repository Layer             │  ← Acesso a dados (JPA)
│   (UsuarioRepository, TrilhaRepository)
└─────────────────────────────────────┘
              ↓
┌─────────────────────────────────────┐
│          Database (H2)              │  ← Persistência
└─────────────────────────────────────┘
```

### **Princípios de DDD Aplicados**
- **Entidades de Domínio**: Usuario, TrilhaDeAprendizagem, Competencia, Matricula
- **Value Objects**: Uso de validações e tipos específicos
- **Repositories**: Abstração de acesso a dados
- **Services**: Lógica de negócio centralizada
- **DTOs**: Transferência de dados entre camadas

---

## 📊 Modelo de Dados

### **Diagrama ER Simplificado**

```
┌─────────────┐       ┌──────────────────────┐       ┌──────────────┐
│  USUARIOS   │       │     MATRICULAS       │       │   TRILHAS    │
├─────────────┤       ├──────────────────────┤       ├──────────────┤
│ id (PK)     │──────<│ usuario_id (FK)      │>──────│ id (PK)      │
│ nome        │       │ trilha_id (FK)       │       │ titulo       │
│ email       │       │ data_matricula       │       │ descricao    │
│ cpf         │       │ progresso            │       │ categoria    │
│ telefone    │       │ status               │       │ nivel        │
│ area_int... │       └──────────────────────┘       │ carga_hor... │
└─────────────┘                                       └──────────────┘
                                                             │
                                                             │ N:M
                                                             ↓
                                                      ┌──────────────┐
                                                      │ COMPETENCIAS │
                                                      ├──────────────┤
                                                      │ id (PK)      │
                                                      │ nome         │
                                                      │ tipo         │
                                                      │ descricao    │
                                                      └──────────────┘
```

### **Entidades Principais**

#### **Usuario**
- Representa profissionais que buscam upskilling/reskilling
- Atributos: nome, email, CPF, telefone, área de interesse, nível de experiência

#### **TrilhaDeAprendizagem**
- Trilhas de conhecimento focadas em competências do futuro
- Atributos: título, descrição, categoria, nível, carga horária, ODS relacionado

#### **Competencia**
- Hard Skills (IA, Cloud, Dados) e Soft Skills (Liderança, Adaptabilidade)
- Atributos: nome, tipo, descrição, relevância para 2030

#### **Matricula**
- Relaciona usuários a trilhas, acompanha progresso
- Atributos: progresso (0-100), status (EM_ANDAMENTO, CONCLUÍDO)

---

## ⚙️ Requisitos

### **Obrigatórios**
- **Java 17** ou superior
- **Maven 3.8+**

### **Opcionais**
- IDE (IntelliJ IDEA, Eclipse, VS Code)
- Postman ou Insomnia (para testar endpoints)

---

## 🚀 Instalação e Execução

### **1. Clone o repositório**

```bash
git clone https://github.com/pacheco365/upskilling-platform.git
cd upskilling-platform
```

### **2. Compile o projeto**

```bash
mvn clean install
```

Este comando irá:
- Baixar todas as dependências
- Compilar o código
- Executar testes (se houver)
- Gerar o JAR executável

### **3. Execute a aplicação**

```bash
mvn spring-boot:run
```

Ou execute o JAR diretamente:

```bash
java -jar target/upskilling-platform-1.0.0.jar
```

### **4. Acesse a aplicação**

- **API Base URL**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console

#### **Configuração do H2 Console:**
- **JDBC URL**: `jdbc:h2:mem:upskilling_db`
- **Username**: `sa`
- **Password**: (deixe em branco)

---

## 📡 Endpoints da API

### **Usuários** - `/api/usuarios`

| Método | Endpoint | Descrição | Status Code |
|--------|----------|-----------|-------------|
| **GET** | `/api/usuarios` | Lista todos os usuários | 200 OK |
| **GET** | `/api/usuarios/{id}` | Busca usuário por ID | 200 OK / 404 Not Found |
| **POST** | `/api/usuarios` | Cria novo usuário | 201 Created / 400 Bad Request |
| **PUT** | `/api/usuarios/{id}` | Atualiza usuário | 200 OK / 404 Not Found |
| **DELETE** | `/api/usuarios/{id}` | Remove usuário | 204 No Content / 404 Not Found |
| **GET** | `/api/usuarios/ativos` | Lista usuários ativos | 200 OK |
| **GET** | `/api/usuarios/area/{area}` | Busca por área de interesse | 200 OK |

### **Trilhas** - `/api/trilhas`

| Método | Endpoint | Descrição | Status Code |
|--------|----------|-----------|-------------|
| **GET** | `/api/trilhas` | Lista todas as trilhas | 200 OK |
| **GET** | `/api/trilhas/{id}` | Busca trilha por ID | 200 OK / 404 Not Found |
| **POST** | `/api/trilhas` | Cria nova trilha | 201 Created / 400 Bad Request |
| **PUT** | `/api/trilhas/{id}` | Atualiza trilha | 200 OK / 404 Not Found |
| **DELETE** | `/api/trilhas/{id}` | Remove trilha | 204 No Content / 404 Not Found |
| **GET** | `/api/trilhas/ativas` | Lista trilhas ativas | 200 OK |
| **GET** | `/api/trilhas/categoria/{cat}` | Busca por categoria | 200 OK |
| **GET** | `/api/trilhas/nivel/{nivel}` | Busca por nível | 200 OK |
| **GET** | `/api/trilhas/populares` | Lista mais populares | 200 OK |

---

## 📝 Exemplos de Uso

### **1. Criar Novo Usuário**

**Request:**
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "areaInteresse": "TECNOLOGIA",
  "nivelExperiencia": "INICIANTE",
  "objetivoAprendizagem": "Transição para área de dados"
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "areaInteresse": "TECNOLOGIA",
  "nivelExperiencia": "INICIANTE",
  "objetivoAprendizagem": "Transição para área de dados",
  "dataCadastro": "2025-11-21T23:30:00",
  "ativo": true
}
```

### **2. Buscar Usuário por ID**

**Request:**
```http
GET http://localhost:8080/api/usuarios/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "nome": "Maria Silva",
  "email": "maria.silva@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "areaInteresse": "TECNOLOGIA",
  "nivelExperiencia": "INICIANTE",
  "objetivoAprendizagem": "Transição para área de dados",
  "dataCadastro": "2025-11-21T23:30:00",
  "ativo": true
}
```

### **3. Listar Todos os Usuários**

**Request:**
```http
GET http://localhost:8080/api/usuarios
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Ana Silva",
    "email": "ana.silva@email.com",
    "cpf": "111.222.333-44",
    ...
  },
  {
    "id": 2,
    "nome": "Carlos Mendes",
    "email": "carlos.mendes@email.com",
    "cpf": "222.333.444-55",
    ...
  }
]
```

### **4. Criar Nova Trilha**

**Request:**
```http
POST http://localhost:8080/api/trilhas
Content-Type: application/json

{
  "titulo": "Python para Análise de Dados",
  "descricao": "Aprenda Python aplicado à análise de dados, visualização e machine learning básico",
  "categoria": "TECNOLOGIA",
  "nivelDificuldade": "INICIANTE",
  "cargaHoraria": 60,
  "odsRelacionado": "ODS 4 - Educação de Qualidade",
  "certificadoDisponivel": true
}
```

**Response (201 Created):**
```json
{
  "id": 9,
  "titulo": "Python para Análise de Dados",
  "descricao": "Aprenda Python aplicado à análise de dados, visualização e machine learning básico",
  "categoria": "TECNOLOGIA",
  "nivelDificuldade": "INICIANTE",
  "cargaHoraria": 60,
  "odsRelacionado": "ODS 4 - Educação de Qualidade",
  "certificadoDisponivel": true,
  "dataCriacao": "2025-11-21T23:35:00",
  "ativa": true,
  "numeroInscritos": 0
}
```

### **5. Atualizar Usuário**

**Request:**
```http
PUT http://localhost:8080/api/usuarios/1
Content-Type: application/json

{
  "nome": "Maria Silva Santos",
  "email": "maria.silva@email.com",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "areaInteresse": "TECNOLOGIA",
  "nivelExperiencia": "INTERMEDIÁRIO",
  "objetivoAprendizagem": "Especialização em Machine Learning"
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "nome": "Maria Silva Santos",
  "email": "maria.silva@email.com",
  "nivelExperiencia": "INTERMEDIÁRIO",
  "objetivoAprendizagem": "Especialização em Machine Learning",
  ...
}
```

### **6. Deletar Trilha**

**Request:**
```http
DELETE http://localhost:8080/api/trilhas/9
```

**Response (204 No Content):**
```
(Sem corpo na resposta)
```

### **7. Buscar Trilhas por Categoria**

**Request:**
```http
GET http://localhost:8080/api/trilhas/categoria/TECNOLOGIA
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "titulo": "Fundamentos de Inteligência Artificial",
    "categoria": "TECNOLOGIA",
    ...
  },
  {
    "id": 2,
    "titulo": "Análise de Dados para Negócios",
    "categoria": "TECNOLOGIA",
    ...
  }
]
```

### **8. Exemplo de Erro de Validação**

**Request:**
```http
POST http://localhost:8080/api/usuarios
Content-Type: application/json

{
  "nome": "Jo",
  "email": "email-invalido",
  "cpf": "123456789"
}
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2025-11-21T23:40:00",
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

### **9. Exemplo de Recurso Não Encontrado**

**Request:**
```http
GET http://localhost:8080/api/usuarios/999
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2025-11-21T23:45:00",
  "status": 404,
  "error": "Usuário Não Encontrado",
  "mensagem": "Usuário não encontrado com ID: 999"
}
```

---

## 🧪 Testes

### **Testar com cURL**

```bash
# Listar todos os usuários
curl -X GET http://localhost:8080/api/usuarios

# Criar novo usuário
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "email": "joao@email.com",
    "cpf": "111.222.333-44",
    "telefone": "(11) 99999-9999",
    "areaInteresse": "TECNOLOGIA",
    "nivelExperiencia": "INICIANTE",
    "objetivoAprendizagem": "Aprender IA"
  }'

# Buscar usuário específico
curl -X GET http://localhost:8080/api/usuarios/1

# Deletar usuário
curl -X DELETE http://localhost:8080/api/usuarios/1
```

### **Testar com Postman/Insomnia**

1. Importe a coleção de endpoints
2. Configure a base URL: `http://localhost:8080`
3. Execute as requisições de teste

---

## 📦 Estrutura do Projeto

```
gs-java/
├── src/
│   ├── main/
│   │   ├── java/com/globalsolution/upskilling/
│   │   │   ├── controller/          # Controllers REST
│   │   │   │   ├── UsuarioController.java
│   │   │   │   └── TrilhaController.java
│   │   │   ├── service/             # Lógica de negócio
│   │   │   │   ├── UsuarioService.java
│   │   │   │   └── TrilhaService.java
│   │   │   ├── repository/          # Acesso a dados
│   │   │   │   ├── UsuarioRepository.java
│   │   │   │   ├── TrilhaRepository.java
│   │   │   │   ├── CompetenciaRepository.java
│   │   │   │   └── MatriculaRepository.java
│   │   │   ├── model/               # Entidades JPA
│   │   │   │   ├── Usuario.java
│   │   │   │   ├── TrilhaDeAprendizagem.java
│   │   │   │   ├── Competencia.java
│   │   │   │   └── Matricula.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── UsuarioDTO.java
│   │   │   │   └── TrilhaDTO.java
│   │   │   ├── exception/           # Exceções customizadas
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── UsuarioNaoEncontradoException.java
│   │   │   │   ├── TrilhaNaoEncontradaException.java
│   │   │   │   ├── RecursoJaExisteException.java
│   │   │   │   └── NegocioException.java
│   │   │   └── UpskillApplication.java  # Classe principal
│   │   └── resources/
│   │       ├── application.properties   # Configurações
│   │       └── db/
│   │           ├── schema.sql           # Criação do banco
│   │           └── data.sql             # Dados iniciais (seeds)
│   └── test/                            # Testes (opcional)
├── pom.xml                              # Dependências Maven
└── README.md                            # Este arquivo
```

---

## 🔧 Configuração do Banco de Dados

### **H2 (Padrão - Desenvolvimento)**

Já configurado no `application.properties`. Nenhuma configuração adicional necessária.

### **MySQL (Produção - Opcional)**

1. Crie o banco de dados:
```sql
CREATE DATABASE upskilling_db;
```

2. Edite `application.properties`:
```properties
# Comentar configuração do H2
# spring.datasource.url=jdbc:h2:mem:upskilling_db

# Descomentar e configurar MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/upskilling_db
spring.datasource.username=root
spring.datasource.password=sua_senha
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

---

## 🎓 Conceitos de DDD Implementados

1. **Entidades Ricas**: Modelos com comportamentos (`inscreverEmTrilha()`, `concluir()`)
2. **Value Objects**: Validações com Bean Validation
3. **Repositories**: Abstração de persistência
4. **Services**: Regras de negócio centralizadas
5. **DTOs**: Separação entre camadas
6. **Exception Handling**: Tratamento centralizado com `@RestControllerAdvice`

---

## 👥 Autores

**Grupo:**
- Gabriel Pacheco - RM550191
- Anna Heloisa soto yagyu - RM550360

**Instituição:** FIAP
**Disciplina:** Domain Driven Design – Java
**Ano:** 2025

---

## 📄 Licença

Este projeto é parte da Global Solution 2025 - FIAP.

---

## 🌟 Diferenciais do Projeto

- ✅ **Arquitetura em camadas** bem definida
- ✅ **Validações robustas** com Bean Validation
- ✅ **Tratamento de exceções** centralizado e padronizado
- ✅ **Seeds de dados** realistas focados no futuro do trabalho
- ✅ **Alinhamento aos ODS** da ONU
- ✅ **Código limpo** e bem documentado
- ✅ **RESTful** seguindo boas práticas
- ✅ **Pronto para produção** com suporte a MySQL

---


