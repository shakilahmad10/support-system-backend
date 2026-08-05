package com.support_system.ticket.controller;

import com.support_system.common.enums.TicketStatus;
import com.support_system.ticket.dto.AssignTicketRequest;
import com.support_system.ticket.dto.CreateTicketRequest;
import com.support_system.ticket.dto.TicketResponse;
import com.support_system.ticket.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@RequestMapping("/api/tickets")
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody CreateTicketRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        TicketResponse response = ticketService.createTicketByEmail(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<TicketResponse>> getAllTickets() {
        return ResponseEntity.ok(ticketService.getAllTickets());
    }

    @GetMapping("/customer/{customerId}")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<TicketResponse>> getCustomerTickets(@PathVariable Long customerId) {
        return ResponseEntity.ok(ticketService.getTicketsForCustomer(customerId));
    }

    @GetMapping("/partner/{partnerId}")
    @PreAuthorize("hasRole('PARTNER')")
    public ResponseEntity<List<TicketResponse>> getPartnerTickets(@PathVariable Long partnerId) {
        return ResponseEntity.ok(ticketService.getTicketsForPartner(partnerId));
    }

    @PutMapping("/{ticketId}/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TicketResponse> assignTicket(@PathVariable Long ticketId, @Valid @RequestBody AssignTicketRequest request) {
        return ResponseEntity.ok(ticketService.assignTicket(ticketId, request));
    }

    @PutMapping("/{ticketId}/status")
    @PreAuthorize("hasRole('PARTNER')")
    public ResponseEntity<TicketResponse> updateTicketStatus(@PathVariable Long ticketId, @RequestBody TicketStatus newStatus) {
        return ResponseEntity.ok(ticketService.updateTicketStatus(ticketId, newStatus));
    }
}
