package com.blametech.api_nida.model;

import com.blametech.api_nida.shared.Audit;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tb_user_file")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserFileEntity extends Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ui_user_file_id")
    private UUID id;

    @Column(name = "ui_user_id", nullable = false)
    private UUID userId;

    @Column(name = "ui_file_id", nullable = false)
    private UUID fileId;

    @Column(name = "sm_type_id")
    private Short typeId;

    @Column(name = "sm_status_id", nullable = false)
    private Short statusId;

    @Column(name = "sm_stage_id", nullable = false)
    private Short stageId;


}