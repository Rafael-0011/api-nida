package com.blametech.api_nida.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tb_status")
@Getter
@Setter
public class StatusEntity {

    @Id
    @Column(name = "sm_status_id")
    private Short id;

    @Column(name = "str_status_name", length = 50)
    private String name;

}
