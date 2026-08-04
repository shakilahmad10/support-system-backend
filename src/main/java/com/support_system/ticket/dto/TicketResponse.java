package com.support_system.ticket.dto;

import com.support_system.common.enums.TicketPriority;
import com.support_system.common.enums.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TicketResponse {
    private Long id;
    private String ticketNumber;
    private String title;
    private String description;
    private TicketStatus status;
    private TicketPriority priority;
    private String customerName;
    private String assignedPartnerName;
}
