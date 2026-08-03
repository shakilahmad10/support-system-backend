package com.support_system.partner.entity;

import com.support_system.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "partners")
@Getter
@Setter
public class Partner extends BaseEntity {

    @NotBlank(message = "Partner name is required")
    @Size(max = 100, message = "Partner name must not exceed 100 characters")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @NotBlank(message = "Partner code is required")
    @Size(max = 50, message = "Partner code must not exceed 50 characters")
    @Column(name = "partner_code", nullable = false, unique = true, length = 50)
    private String partnerCode;

    @Column(name = "active", nullable = false)
    private boolean active = true;
}
