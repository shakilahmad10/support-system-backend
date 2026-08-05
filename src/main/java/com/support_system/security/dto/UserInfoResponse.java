package com.support_system.security.dto;

import com.support_system.common.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserInfoResponse {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private Long partnerId;
    private boolean enabled;
}
