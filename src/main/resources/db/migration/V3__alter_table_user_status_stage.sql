-- =========================================================================
-- 1. DESFAZER VÍNCULOS ANTIGOS (Para evitar erros de Constraint)
-- =========================================================================
ALTER TABLE tb_user DROP CONSTRAINT IF EXISTS tb_user_ui_stage_id_fkey;
ALTER TABLE tb_user DROP CONSTRAINT IF EXISTS tb_user_ui_status_id_fkey;

-- Remove as colunas antigas de UUID caso elas ainda existam
ALTER TABLE tb_user DROP COLUMN IF EXISTS ui_stage_id;
ALTER TABLE tb_user DROP COLUMN IF EXISTS ui_status_id;

-- =========================================================================
-- 2. REMOVER E RECRIAR AS TABELAS DE DOMÍNIO COM SMALLINT (sm_)
-- =========================================================================
DROP TABLE IF EXISTS tb_stage CASCADE;
CREATE TABLE tb_stage (
    sm_stage_id SMALLINT PRIMARY KEY, -- Identificador Smallint
    str_stage_name VARCHAR(255) NOT NULL
);

DROP TABLE IF EXISTS tb_status CASCADE;
CREATE TABLE tb_status (
    sm_status_id SMALLINT PRIMARY KEY, -- Identificador Smallint
    str_status_name VARCHAR(50) NOT NULL
);

-- =========================================================================
-- 3. ATUALIZAR A TABELA DE USUÁRIOS COM AS COLUNAS SMALLINT
-- =========================================================================
ALTER TABLE tb_user ADD COLUMN sm_stage_id SMALLINT;
ALTER TABLE tb_user ADD COLUMN sm_status_id SMALLINT;

-- Criar as novas Foreign Keys apontando para as tabelas com o prefixo correto
ALTER TABLE tb_user ADD CONSTRAINT fk_user_stage
    FOREIGN KEY (sm_stage_id) REFERENCES tb_stage (sm_stage_id);

ALTER TABLE tb_user ADD CONSTRAINT fk_user_status
    FOREIGN KEY (sm_status_id) REFERENCES tb_status (sm_status_id);

-- =========================================================================
-- 4. INSERTS DOS DADOS DE SEMENTE (SEED) COM IDs FIXOS
-- =========================================================================

-- Inserts para Estágios (Stages)
INSERT INTO tb_stage (sm_stage_id, str_stage_name) VALUES
(1, 'Onboarding'),
(2, 'Treinamento'),
(3, 'Ativo'),
(4, 'Inativo')
ON CONFLICT (sm_stage_id) DO NOTHING;

-- Inserts para Status
INSERT INTO tb_status (sm_status_id, str_status_name) VALUES
(1, 'Ativo'),
(2, 'Pendente'),
(3, 'Bloqueado')
ON CONFLICT (sm_status_id) DO NOTHING;