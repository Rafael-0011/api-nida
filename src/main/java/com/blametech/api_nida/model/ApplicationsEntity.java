package com.blametech.api_nida.model;

import com.blametech.api_nida.shared.Audit;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tb_applications")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationsEntity extends Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ui_applications_id")
    private UUID id;

    @Column(name = "ui_user_id", nullable = false)
    private UUID userId;

    @Column(name = "ui_vacancy_id", nullable = false)
    private UUID vacancyId;

    @Column(name = "sm_stage_id")
    private Short stageId;

    @Column(name = "str_applications_description", length = 500)
    private String description;

}

