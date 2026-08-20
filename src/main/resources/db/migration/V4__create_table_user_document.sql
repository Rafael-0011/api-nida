

CREATE TABLE tb_user_document (
    ui_user_document_id UUID PRIMARY KEY,
    ui_user_id UUID NOT NULL,
    ui_document_id UUID NOT NULL,
    sm_status_id SMALLINT NOT NULL,
    sm_stage_id SMALLINT NOT NULL,
    dat_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dat_updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ui_user_id) REFERENCES tb_user (ui_user_id),
    FOREIGN KEY (ui_document_id) REFERENCES tb_document (ui_document_id),
    FOREIGN KEY (sm_status_id) REFERENCES tb_status (sm_status_id),
    FOREIGN KEY (sm_stage_id) REFERENCES tb_stage (sm_stage_id)

);