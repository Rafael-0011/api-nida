package com.blametech.api_nida.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "tb_type")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TypeEntity {

    @Id
    @Column(name = "sm_type_id")
    private Short id;

    @Column(name = "str_type_name", length = 100)
    private String name;
}

