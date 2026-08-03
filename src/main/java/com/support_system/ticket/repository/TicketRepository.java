package com.support_system.ticket.repository;

import com.support_system.partner.entity.Partner;
import com.support_system.ticket.entity.Ticket;
import com.support_system.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByCustomer(User customer);

    List<Ticket> findByAssignedPartner(Partner assignedPartner);
}
