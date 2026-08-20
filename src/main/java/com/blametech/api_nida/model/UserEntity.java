package com.blametech.api_nida.model;

import com.blametech.api_nida.shared.Audit;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tb_user")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity extends Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ui_user_id")
    private UUID id;

    @Column(name = "str_user_username", length = 255)
    private String username;

    @Column(name = "str_user_password", length = 255)
    private String password;

    @Column(name = "str_user_email", unique = true, length = 255)
    private String email;

    @Column(name = "sm_stage_id")
    private Short stage;

    @Column(name = "sm_status_id")
    private Short status;

    @ManyToMany
    @JoinTable(
            name = "tb_user_role",
            joinColumns = @JoinColumn(name = "ui_user_id"),
            inverseJoinColumns = @JoinColumn(name = "sm_role_id")
    )
    private Set<RoleEntity> roles;

}
