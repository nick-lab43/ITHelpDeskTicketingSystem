package com.nicklab43.helpdesk.ticket;
import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface TicketRepository extends JpaRepository<Ticket,Long>{List<Ticket> findByRequester_EmailIgnoreCaseOrderByCreatedAtDesc(String email);List<Ticket> findAllByOrderByCreatedAtDesc();}
