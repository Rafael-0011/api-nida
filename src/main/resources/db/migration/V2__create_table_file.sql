CREATE TABLE IF NOT EXISTS tb_file (
    ui_file_id UUID PRIMARY KEY,
    str_original_name VARCHAR(255) NOT NULL,
    str_object_name VARCHAR(500) NOT NULL,
    str_content_type VARCHAR(100),
    int_file_size BIGINT,
    dat_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dat_updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );