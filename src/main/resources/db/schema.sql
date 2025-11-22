-- ===================================================================
-- SCHEMA SQL - PLATAFORMA DE UPSKILLING/RESKILLING
-- Global Solution 2025 - O Futuro do Trabalho
-- ODS: 4 (Educação de Qualidade), 8 (Trabalho Decente),
--      9 (Indústria, Inovação), 10 (Redução das Desigualdades)
-- ===================================================================

-- Remover tabelas se existirem (ordem inversa das FKs)
DROP TABLE IF EXISTS matriculas;
DROP TABLE IF EXISTS trilha_competencia;
DROP TABLE IF EXISTS competencias;
DROP TABLE IF EXISTS trilhas;
DROP TABLE IF EXISTS usuarios;

-- ===================================================================
-- TABELA: USUARIOS
-- Representa os usuários da plataforma que buscam upskilling/reskilling
-- ===================================================================
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    area_interesse VARCHAR(100),
    nivel_experiencia VARCHAR(50),
    objetivo_aprendizagem VARCHAR(255),
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ativo BOOLEAN DEFAULT TRUE
);

-- ===================================================================
-- TABELA: TRILHAS
-- Trilhas de aprendizagem focadas em competências do futuro
-- ===================================================================
CREATE TABLE trilhas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    descricao TEXT NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    nivel_dificuldade VARCHAR(50) NOT NULL,
    carga_horaria INTEGER NOT NULL,
    ods_relacionado VARCHAR(100),
    certificado_disponivel BOOLEAN DEFAULT TRUE,
    data_criacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ativa BOOLEAN DEFAULT TRUE
);

-- ===================================================================
-- TABELA: COMPETENCIAS
-- Competências do futuro (hard skills e soft skills)
-- ===================================================================
CREATE TABLE competencias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    tipo VARCHAR(50) NOT NULL,
    descricao TEXT,
    relevancia_2030 VARCHAR(50)
);

-- ===================================================================
-- TABELA: TRILHA_COMPETENCIA (N para N)
-- Relacionamento entre trilhas e competências
-- ===================================================================
CREATE TABLE trilha_competencia (
    trilha_id BIGINT NOT NULL,
    competencia_id BIGINT NOT NULL,
    PRIMARY KEY (trilha_id, competencia_id),
    FOREIGN KEY (trilha_id) REFERENCES trilhas(id) ON DELETE CASCADE,
    FOREIGN KEY (competencia_id) REFERENCES competencias(id) ON DELETE CASCADE
);

-- ===================================================================
-- TABELA: MATRICULAS
-- Inscrições dos usuários nas trilhas
-- ===================================================================
CREATE TABLE matriculas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NOT NULL,
    trilha_id BIGINT NOT NULL,
    data_matricula TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    progresso INTEGER DEFAULT 0,
    status VARCHAR(50) DEFAULT 'EM_ANDAMENTO',
    data_conclusao TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (trilha_id) REFERENCES trilhas(id) ON DELETE CASCADE,
    UNIQUE (usuario_id, trilha_id)
);

-- Índices para melhor performance
CREATE INDEX idx_usuario_email ON usuarios(email);
CREATE INDEX idx_trilha_categoria ON trilhas(categoria);
CREATE INDEX idx_matricula_usuario ON matriculas(usuario_id);
CREATE INDEX idx_matricula_trilha ON matriculas(trilha_id);
