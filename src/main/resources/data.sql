-- Inserir competências
INSERT
IGNORE INTO competencias (nome, categoria, descricao) VALUES
('Inteligência Artificial', 'Tecnologia', 'Compreensão de IA e machine learning'),
('Análise de Dados', 'Tecnologia', 'Uso de dados para tomada de decisão'),
('Empatia', 'Humana', 'Capacidade de entender emoções e perspectivas'),
('Colaboração Remota', 'Humana', 'Trabalho eficaz em times distribuídos'),
('Pensamento Crítico', 'Humana', 'Análise lógica e resolução de problemas'),
('Cloud Computing', 'Tecnologia', 'Computação em nuvem e infraestrutura'),
('Cybersecurity', 'Tecnologia', 'Segurança da informação e proteção de dados'),
('Liderança Adaptativa', 'Humana', 'Liderança em ambientes de mudança');

-- Inserir trilhas
INSERT
IGNORE INTO trilhas (nome, descricao, nivel, carga_horaria, foco_principal) VALUES
('Trilha IA para Negócios', 'Aprenda a usar IA no dia a dia corporativo', 'INTERMEDIARIO', 40, 'IA Aplicada'),
('Trilha Análise de Dados Avançada', 'Do básico ao avançado em ciência de dados', 'AVANCADO', 80, 'Data Science'),
('Trilha Soft Skills 2030', 'Desenvolva competências humanas essenciais', 'INICIANTE', 30, 'Competências Humanas'),
('Trilha DevOps e Cloud', 'Domine infraestrutura moderna', 'INTERMEDIARIO', 60, 'Cloud & DevOps');

-- Associar competências às trilhas
INSERT
IGNORE INTO trilha_competencia (trilha_id, competencia_id) VALUES
(1, 1), (1, 2),  -- IA para Negócios: IA + Dados
(2, 2),          -- Análise de Dados: Dados
(3, 3), (3, 4), (3, 5), (3, 8),  -- Soft Skills: Empatia + Colaboração + Pensamento Crítico + Liderança
(4, 6), (4, 7);  -- DevOps: Cloud + Cybersecurity

-- Inserir usuários
INSERT
IGNORE INTO usuarios (nome, email, area_atuacao, nivel_carreira, data_cadastro) VALUES
('Ana Silva', 'ana@exemplo.com', 'TI', 'Pleno', '2025-11-11'),
('Carlos Santos', 'carlos@exemplo.com', 'Marketing', 'Junior', '2025-11-10'),
('Mariana Costa', 'mariana@exemplo.com', 'RH', 'Senior', '2025-11-09'),
('Pedro Oliveira', 'pedro@exemplo.com', 'Vendas', 'Pleno', '2025-11-08');

-- Inserir matrículas (usando os novos status)
INSERT
IGNORE INTO matriculas (usuario_id, trilha_id, data_inscricao, status) VALUES
(1, 1, '2025-11-11', 'EM_ANDAMENTO'),  -- Ana na trilha de IA
(1, 3, '2025-11-10', 'CONCLUIDA'),      -- Ana completou Soft Skills
(2, 1, '2025-11-10', 'ATIVA'),          -- Carlos iniciando IA
(3, 3, '2025-11-09', 'EM_ANDAMENTO'),   -- Mariana fazendo Soft Skills
(4, 4, '2025-11-08', 'ATIVA');          -- Pedro na trilha DevOps