package com.blametech.api_nida.model;

import com.blametech.api_nida.shared.Audit;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "tb_file")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FileEntity extends Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ui_file_id")
    private UUID id;

    @Column(name = "str_original_name")
    private String originalName;

    @Column(name = "str_object_name")
    private String objectName;

    @Column(name = "str_content_type")
    private String contentType;

    @Column(name = "int_file_size")
    private Long fileSize;

}