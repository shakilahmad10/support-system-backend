package com.support_system.ticket.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignTicketRequest {

    @NotNull(message = "Partner id is required")
    private Long partnerId;
}
