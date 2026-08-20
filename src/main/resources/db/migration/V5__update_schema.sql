-- =========================================================================
-- V5 MIGRATION: Update schema with new tables and relationships
-- =========================================================================

-- =========================================================================
-- 1. FIX tb_stage TABLE - Correct VARCHAR size from 255 to 50
-- =========================================================================
ALTER TABLE tb_stage ALTER COLUMN str_stage_name TYPE VARCHAR(50);

-- =========================================================================
-- 2. CREATE tb_type TABLE
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_type (
    sm_type_id SMALLINT PRIMARY KEY,
    str_type_name VARCHAR(100) NOT NULL
);

-- =========================================================================
-- 3. UPDATE tb_vacancy TABLE
-- =========================================================================
-- Add sm_status_id column if it doesn't exist (Aqui o IF NOT EXISTS funciona)
ALTER TABLE tb_vacancy ADD COLUMN IF NOT EXISTS sm_status_id SMALLINT;

-- Update str_vacancy_description to VARCHAR(1000) if needed
ALTER TABLE tb_vacancy ALTER COLUMN str_vacancy_description TYPE VARCHAR(1000);

-- CORRIGIDO: Removido o 'IF NOT EXISTS' que o Postgres não aceita em Constraints
ALTER TABLE tb_vacancy ADD CONSTRAINT fk_vacancy_status
    FOREIGN KEY (sm_status_id) REFERENCES tb_status (sm_status_id);

-- =========================================================================
-- 4. CREATE tb_user_file TABLE (replacing tb_user_document)
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_user_file (
    ui_user_file_id UUID PRIMARY KEY,
    sm_type_id SMALLINT,
    ui_user_id UUID NOT NULL,
    ui_file_id UUID NOT NULL,
    sm_status_id SMALLINT,
    sm_stage_id SMALLINT,
    dat_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dat_updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ui_user_id) REFERENCES tb_user (ui_user_id),
    FOREIGN KEY (ui_file_id) REFERENCES tb_file (ui_file_id),
    FOREIGN KEY (sm_type_id) REFERENCES tb_type (sm_type_id),
    FOREIGN KEY (sm_status_id) REFERENCES tb_status (sm_status_id),
    FOREIGN KEY (sm_stage_id) REFERENCES tb_stage (sm_stage_id)
);

-- =========================================================================
-- 5. CREATE tb_applications TABLE
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_applications (
    ui_applications_id UUID PRIMARY KEY,
    ui_user_id UUID NOT NULL,
    ui_vacancy_id UUID NOT NULL,
    sm_stage_id SMALLINT,
    str_applications_description VARCHAR(500),
    dat_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dat_updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ui_user_id) REFERENCES tb_user (ui_user_id),
    FOREIGN KEY (ui_vacancy_id) REFERENCES tb_vacancy (ui_vacancy_id),
    FOREIGN KEY (sm_stage_id) REFERENCES tb_stage (sm_stage_id)
);

-- =========================================================================
-- 6. CREATE tb_role TABLE
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_role (
    sm_role_id SMALLINT PRIMARY KEY,
    str_role_name VARCHAR(50) NOT NULL
);

-- =========================================================================
-- 7. CREATE tb_user_role TABLE
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_user_role (
    ui_user_id UUID NOT NULL,
    sm_role_id SMALLINT NOT NULL,
    PRIMARY KEY (ui_user_id, sm_role_id),
    FOREIGN KEY (ui_user_id) REFERENCES tb_user (ui_user_id),
    FOREIGN KEY (sm_role_id) REFERENCES tb_role (sm_role_id)
);

-- =========================================================================
-- 8. CREATE tb_permission TABLE
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_permission (
    sm_permission_id SMALLINT PRIMARY KEY,
    str_permission_name VARCHAR(100) NOT NULL
);

-- =========================================================================
-- 9. CREATE tb_role_permission TABLE
-- =========================================================================
CREATE TABLE IF NOT EXISTS tb_role_permission (
    sm_role_id SMALLINT NOT NULL,
    sm_permission_id SMALLINT NOT NULL,
    PRIMARY KEY (sm_role_id, sm_permission_id),
    FOREIGN KEY (sm_role_id) REFERENCES tb_role (sm_role_id),
    FOREIGN KEY (sm_permission_id) REFERENCES tb_permission (sm_permission_id)
);

-- =========================================================================
-- 10. SEED DATA (Optional - insert base roles, permissions, and types)
-- =========================================================================

-- Insert base roles
INSERT INTO tb_role (sm_role_id, str_role_name) VALUES
(1, 'Admin'),
(2, 'User'),
(3, 'Manager')
ON CONFLICT (sm_role_id) DO NOTHING;

-- Insert base permissions
INSERT INTO tb_permission (sm_permission_id, str_permission_name) VALUES
(1, 'READ'),
(2, 'WRITE'),
(3, 'DELETE'),
(4, 'ADMIN')
ON CONFLICT (sm_permission_id) DO NOTHING;

-- Insert base types
INSERT INTO tb_type (sm_type_id, str_type_name) VALUES
(1, 'Resume'),
(2, 'Certificate'),
(3, 'Document')
ON CONFLICT (sm_type_id) DO NOTHING;






