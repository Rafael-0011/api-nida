package com.blametech.api_nida.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "tb_permission")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PermissionEntity {

    @Id
    @Column(name = "sm_permission_id")
    private Short id;

    @Column(name = "str_permission_name", length = 100)
    private String name;
}

