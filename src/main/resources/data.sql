-- 1. Inserção de Usuários
INSERT INTO tb_usuario (id, nome, email, senha, perfil, responsavel_id) VALUES
(1, 'Carlos Admin', 'admin@escola.com', '123456', 'ADMINISTRATIVO', NULL),
(2, 'Prof. Girafales', 'professor@escola.com', '123456', 'PROFESSOR', NULL),
(3, 'Seu Madruga', 'responsavel@escola.com', '123456', 'RESPONSAVEL', NULL),
(4, 'Chaves Silva', 'aluno1@escola.com', '123456', 'ALUNO', 3),
(5, 'Chiquinha Neves', 'aluno2@escola.com', '123456', 'ALUNO', 3)
ON CONFLICT (id) DO NOTHING;

-- 2. Inserção de Alunos
INSERT INTO tb_aluno (id, nome, etapa_educacao) VALUES
(1, 'Miguel Silva', 'Ensino Fundamental I'),
(2, 'Chaves Silva', 'Ensino Fundamental I'),
(3, 'Chiquinha Neves', 'Ensino Fundamental I')
ON CONFLICT (id) DO NOTHING;

-- 3. Inserção de Turmas
INSERT INTO tb_turma (id, nome, codigo, professor_id) VALUES
(1, 'Matemática 1º Ano', 'MAT-101', 2),
(2, 'História 1º Ano', 'HIS-101', 2)
ON CONFLICT (id) DO NOTHING;

-- 4. Inserção de Tarefas
INSERT INTO tb_tarefa (id, titulo, descricao, data_entrega, turma_id) VALUES
(1, 'Exercícios de Álgebra', 'Resolver página 45 do livro', '2026-08-20', 1),
(2, 'Resumo sobre o Brasil Colônia', 'Mínimo de 2 páginas', '2026-08-25', 2)
ON CONFLICT (id) DO NOTHING;

-- DROP TABLE IF EXISTS tb_tarefa_aluno CASCADE;
-- 5. Status das Tarefas dos Alunos
ALTER TABLE tb_tarefa_aluno DROP CONSTRAINT IF EXISTS tb_tarefa_aluno_status_check;

-- Cria a nova constraint atualizada com todos os status do Enum
ALTER TABLE tb_tarefa_aluno
ADD CONSTRAINT tb_tarefa_aluno_status_check
CHECK (status IN ('PENDENTE', 'EM_ABERTO', 'CONCLUIDA', 'CANCELADA'));

INSERT INTO tb_tarefa_aluno (id, tarefa_id, aluno_id, status) VALUES
(1, 1, 1, 'PENDENTE'),
(3, 2, 1, 'EM_ABERTO'),
(4, 1, 1, 'CONCLUIDA'),
(5, 2, 2, 'CANCELADA')
ON CONFLICT (id) DO NOTHING;

-- 6. Faturas
INSERT INTO tb_fatura (id, responsavel_id, aluno_id, valor, data_vencimento, status) VALUES
(1, 3, 4, 450.00, '2026-08-10', 'ATRASADO'),
(2, 3, 4, 450.00, '2026-09-10', 'PENDENTE')
ON CONFLICT (id) DO NOTHING;