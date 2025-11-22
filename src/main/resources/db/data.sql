-- ===================================================================
-- DATA SQL - SEEDS INICIAIS
-- Dados de exemplo para a Plataforma de Upskilling/Reskilling
-- ===================================================================

-- ===================================================================
-- COMPETÊNCIAS DO FUTURO (Hard Skills e Soft Skills)
-- ===================================================================
INSERT INTO competencias (nome, tipo, descricao, relevancia_2030) VALUES
('Inteligência Artificial', 'HARD_SKILL', 'Conhecimento em IA, Machine Learning e Deep Learning', 'CRÍTICA'),
('Análise de Dados', 'HARD_SKILL', 'Capacidade de analisar e interpretar grandes volumes de dados', 'CRÍTICA'),
('Cloud Computing', 'HARD_SKILL', 'Conhecimento em infraestrutura e serviços em nuvem', 'ALTA'),
('Desenvolvimento Ágil', 'HARD_SKILL', 'Metodologias ágeis e práticas DevOps', 'ALTA'),
('Cibersegurança', 'HARD_SKILL', 'Proteção de sistemas e dados contra ameaças digitais', 'CRÍTICA'),
('IoT e Automação', 'HARD_SKILL', 'Internet das Coisas e automação de processos', 'ALTA'),
('Design Thinking', 'SOFT_SKILL', 'Abordagem centrada no usuário para solução de problemas', 'ALTA'),
('Pensamento Crítico', 'SOFT_SKILL', 'Capacidade de análise e tomada de decisão fundamentada', 'CRÍTICA'),
('Inteligência Emocional', 'SOFT_SKILL', 'Habilidade de reconhecer e gerenciar emoções', 'ALTA'),
('Adaptabilidade', 'SOFT_SKILL', 'Flexibilidade para se adaptar a mudanças', 'CRÍTICA'),
('Colaboração Digital', 'SOFT_SKILL', 'Trabalho em equipe em ambientes remotos/híbridos', 'ALTA'),
('Liderança Inclusiva', 'SOFT_SKILL', 'Liderança que valoriza diversidade e inclusão', 'ALTA');

-- ===================================================================
-- TRILHAS DE APRENDIZAGEM
-- ===================================================================
INSERT INTO trilhas (titulo, descricao, categoria, nivel_dificuldade, carga_horaria, ods_relacionado, certificado_disponivel) VALUES
('Fundamentos de Inteligência Artificial',
 'Aprenda os conceitos básicos de IA, Machine Learning e suas aplicações no mercado de trabalho. Prepare-se para trabalhar com tecnologias que estão transformando todas as indústrias.',
 'TECNOLOGIA', 'INICIANTE', 60, 'ODS 4 - Educação de Qualidade', TRUE),

('Análise de Dados para Negócios',
 'Domine técnicas de análise de dados, visualização e storytelling com dados. Torne-se capaz de extrair insights valiosos para tomada de decisões estratégicas.',
 'TECNOLOGIA', 'INTERMEDIÁRIO', 80, 'ODS 8 - Trabalho Decente', TRUE),

('Cloud Computing e DevOps',
 'Aprenda a trabalhar com infraestrutura em nuvem (AWS, Azure, GCP) e práticas DevOps. Essencial para profissionais de TI do futuro.',
 'TECNOLOGIA', 'INTERMEDIÁRIO', 100, 'ODS 9 - Indústria e Inovação', TRUE),

('Cibersegurança Essencial',
 'Proteja sistemas e dados contra ameaças cibernéticas. Aprenda sobre segurança da informação, ethical hacking e compliance.',
 'TECNOLOGIA', 'AVANÇADO', 120, 'ODS 9 - Indústria e Inovação', TRUE),

('Design Thinking e Inovação',
 'Desenvolva habilidades de pensamento criativo e centrado no usuário. Aprenda metodologias de inovação aplicáveis a qualquer área.',
 'SOFT_SKILLS', 'INICIANTE', 40, 'ODS 8 - Trabalho Decente', TRUE),

('Liderança no Mundo Digital',
 'Torne-se um líder preparado para ambientes híbridos e remotos. Desenvolva inteligência emocional, comunicação eficaz e gestão de equipes distribuídas.',
 'SOFT_SKILLS', 'INTERMEDIÁRIO', 60, 'ODS 10 - Redução das Desigualdades', TRUE),

('Transformação Digital para Gestores',
 'Entenda como liderar processos de transformação digital em organizações. Aprenda sobre cultura digital, mudança organizacional e inovação.',
 'GESTÃO', 'INTERMEDIÁRIO', 70, 'ODS 9 - Indústria e Inovação', TRUE),

('Automação e Futuro do Trabalho',
 'Prepare-se para trabalhar ao lado de sistemas automatizados e IA. Entenda quais habilidades serão essenciais e como se requalificar.',
 'TECNOLOGIA', 'INICIANTE', 50, 'ODS 4 - Educação de Qualidade', TRUE);

-- ===================================================================
-- RELACIONAMENTO TRILHAS E COMPETÊNCIAS
-- ===================================================================
-- Trilha 1: Fundamentos de IA
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (1, 1), (1, 2), (1, 8);

-- Trilha 2: Análise de Dados
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (2, 2), (2, 8), (2, 7);

-- Trilha 3: Cloud e DevOps
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (3, 3), (3, 4), (3, 10);

-- Trilha 4: Cibersegurança
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (4, 5), (4, 8), (4, 10);

-- Trilha 5: Design Thinking
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (5, 7), (5, 8), (5, 11);

-- Trilha 6: Liderança Digital
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (6, 9), (6, 11), (6, 12);

-- Trilha 7: Transformação Digital
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (7, 7), (7, 10), (7, 12);

-- Trilha 8: Automação
INSERT INTO trilha_competencia (trilha_id, competencia_id) VALUES (8, 1), (8, 6), (8, 10);

-- ===================================================================
-- USUÁRIOS DE EXEMPLO
-- ===================================================================
INSERT INTO usuarios (nome, email, cpf, telefone, area_interesse, nivel_experiencia, objetivo_aprendizagem) VALUES
('Ana Silva', 'ana.silva@email.com', '111.222.333-44', '(11) 98765-4321', 'TECNOLOGIA', 'INICIANTE', 'Transição de carreira para área de dados'),
('Carlos Mendes', 'carlos.mendes@email.com', '222.333.444-55', '(11) 97654-3210', 'TECNOLOGIA', 'INTERMEDIÁRIO', 'Aprimorar conhecimentos em Cloud e DevOps'),
('Beatriz Costa', 'beatriz.costa@email.com', '333.444.555-66', '(21) 96543-2109', 'SOFT_SKILLS', 'AVANÇADO', 'Desenvolver liderança para gestão remota'),
('Diego Oliveira', 'diego.oliveira@email.com', '444.555.666-77', '(11) 95432-1098', 'TECNOLOGIA', 'INTERMEDIÁRIO', 'Especialização em Inteligência Artificial'),
('Fernanda Santos', 'fernanda.santos@email.com', '555.666.777-88', '(31) 94321-0987', 'GESTÃO', 'AVANÇADO', 'Liderar transformação digital na empresa');

-- ===================================================================
-- MATRÍCULAS DE EXEMPLO
-- ===================================================================
INSERT INTO matriculas (usuario_id, trilha_id, progresso, status) VALUES
(1, 1, 30, 'EM_ANDAMENTO'),
(1, 2, 0, 'EM_ANDAMENTO'),
(2, 3, 75, 'EM_ANDAMENTO'),
(3, 6, 100, 'CONCLUÍDO'),
(4, 1, 50, 'EM_ANDAMENTO'),
(5, 7, 40, 'EM_ANDAMENTO');

-- Atualizar data de conclusão para matrículas concluídas
UPDATE matriculas SET data_conclusao = CURRENT_TIMESTAMP WHERE status = 'CONCLUÍDO';
