package com.support_system.ticket.service;

import com.support_system.common.enums.TicketStatus;
import com.support_system.partner.entity.Partner;
import com.support_system.partner.repository.PartnerRepository;
import com.support_system.ticket.dto.AssignTicketRequest;
import com.support_system.ticket.dto.CreateTicketRequest;
import com.support_system.ticket.dto.TicketResponse;
import com.support_system.ticket.entity.Ticket;
import com.support_system.ticket.repository.TicketRepository;
import com.support_system.user.entity.User;
import com.support_system.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final PartnerRepository partnerRepository;

    @Transactional
    public TicketResponse createTicket(Long customerId, CreateTicketRequest request) {
        User customer = userRepository.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        Ticket ticket = new Ticket();
        ticket.setTicketNumber("TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setPriority(request.getPriority());
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCustomer(customer);

        Ticket saved = ticketRepository.save(ticket);
        return toResponse(saved);
    }

    @Transactional
    public TicketResponse createTicketByEmail(String email, CreateTicketRequest request) {
        User customer = userRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        Ticket ticket = new Ticket();
        ticket.setTicketNumber("TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setPriority(request.getPriority());
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCustomer(customer);

        Ticket saved = ticketRepository.save(ticket);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll().stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> getTicketsForCustomer(Long customerId) {
        User customer = userRepository.findById(customerId)
            .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        return ticketRepository.findByCustomer(customer).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> getTicketsForPartner(Long partnerId) {
        Partner partner = partnerRepository.findById(partnerId)
            .orElseThrow(() -> new IllegalArgumentException("Partner not found"));
        return ticketRepository.findByAssignedPartner(partner).stream()
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public TicketResponse assignTicket(Long ticketId, AssignTicketRequest request) {
        Ticket ticket = ticketRepository.findById(ticketId)
            .orElseThrow(() -> new IllegalArgumentException("Ticket not found"));

        Partner partner = partnerRepository.findById(request.getPartnerId())
            .orElseThrow(() -> new IllegalArgumentException("Partner not found"));

        ticket.setAssignedPartner(partner);
        ticket.setStatus(TicketStatus.ASSIGNED);
        Ticket saved = ticketRepository.save(ticket);
        return toResponse(saved);
    }

    @Transactional
    public TicketResponse updateTicketStatus(Long ticketId, TicketStatus newStatus) {
        Ticket ticket = ticketRepository.findById(ticketId)
            .orElseThrow(() -> new IllegalArgumentException("Ticket not found"));

        ticket.setStatus(newStatus);
        Ticket saved = ticketRepository.save(ticket);
        return toResponse(saved);
    }

    private TicketResponse toResponse(Ticket ticket) {
        return new TicketResponse(
            ticket.getId(),
            ticket.getTicketNumber(),
            ticket.getTitle(),
            ticket.getDescription(),
            ticket.getStatus(),
            ticket.getPriority(),
            ticket.getCustomer() != null ? ticket.getCustomer().getName() : null,
            ticket.getAssignedPartner() != null ? ticket.getAssignedPartner().getName() : null
        );
    }
}
