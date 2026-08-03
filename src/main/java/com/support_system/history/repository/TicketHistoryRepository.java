package com.support_system.history.repository;

import com.support_system.history.entity.TicketHistory;
import com.support_system.ticket.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketHistoryRepository extends JpaRepository<TicketHistory, Long> {

    List<TicketHistory> findByTicketOrderByCreatedAtAsc(Ticket ticket);
}
