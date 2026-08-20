package com.blametech.api_nida.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "tb_role")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleEntity {

    @Id
    @Column(name = "sm_role_id")
    private Short id;

    @ManyToMany
    @JoinTable(
            name = "tb_role_permission",
            joinColumns = @JoinColumn(name = "sm_role_id"),
            inverseJoinColumns = @JoinColumn(name = "sm_permission_id")
    )
    private Set<PermissionEntity> permissions;
}

