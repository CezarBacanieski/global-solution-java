INSERT INTO competencias (nome, categoria, descricao)
VALUES ('Inteligência Artificial', 'Tecnologia', 'Compreensão de IA e machine learning'),
       ('Análise de Dados', 'Tecnologia', 'Uso de dados para tomada de decisão'),
       ('Empatia', 'Humana', 'Capacidade de entender emoções e perspectivas'),
       ('Colaboração Remota', 'Humana', 'Trabalho eficaz em times distribuídos');


INSERT INTO trilhas (nome, descricao, nivel, carga_horaria, foco_principal)
VALUES ('Trilha IA para Negócios', 'Aprenda a usar IA no dia a dia corporativo', 'INTERMEDIARIO', 40, 'IA Aplicada');


INSERT INTO trilha_competencia (trilha_id, competencia_id)
VALUES (1, 1),
       (1, 2);


INSERT INTO usuarios (nome, email, area_atuacao, nivel_carreira, data_cadastro)
VALUES ('Ana Silva', 'ana@exemplo.com', 'TI', 'Pleno', '2025-11-11');


INSERT INTO matriculas (usuario_id, trilha_id, data_inscricao, status)
VALUES (1, 1, '2025-11-11', 'ATIVA');