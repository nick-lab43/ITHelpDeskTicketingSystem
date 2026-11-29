package com.nicklab43.helpdesk.ticket;

import com.nicklab43.helpdesk.user.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.access.AccessDeniedException;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceTest {
    @Mock TicketRepository tickets;
    @Mock UserRepository users;
    @Mock TicketHistoryRepository history;
    @Mock TicketCommentRepository comments;
    @InjectMocks TicketService service;

    User requester;
    User technician;
    Ticket ticket;

    @BeforeEach
    void setup() {
        requester = new User("requester@example.com", "Req", "User", "hash", Role.REQUESTER);
        technician = new User("tech@example.com", "Tech", "User", "hash", Role.TECHNICIAN);
        ticket = new Ticket("Printer issue", "Printer will not print", TicketPriority.MEDIUM, requester);
    }

    @Test
    void createUsesAuthenticatedRequesterAndDefaultPriority() {
        when(users.findByEmailIgnoreCase("requester@example.com")).thenReturn(Optional.of(requester));
        when(tickets.save(any(Ticket.class))).thenAnswer(inv -> inv.getArgument(0));

        TicketResponse result = service.create(new TicketRequest(" Printer issue ", " Description ", null), "requester@example.com");

        assertEquals("Printer issue", result.title());
        assertEquals("Description", result.description());
        assertEquals(TicketPriority.MEDIUM, result.priority());
        assertEquals("requester@example.com", result.requesterEmail());
    }

    @Test
    void requesterListIsScopedToOwnTickets() {
        when(tickets.findByRequester_EmailIgnoreCaseOrderByCreatedAtDesc("requester@example.com")).thenReturn(List.of(ticket));

        List<TicketResponse> result = service.list("requester@example.com", Role.REQUESTER, null, null, null, null, null);

        assertEquals(1, result.size());
        verify(tickets).findByRequester_EmailIgnoreCaseOrderByCreatedAtDesc("requester@example.com");
        verify(tickets, never()).findAllByOrderByCreatedAtDesc();
    }

    @Test
    void requesterCannotReadAnotherUsersTicket() {
        when(tickets.findById(1L)).thenReturn(Optional.of(ticket));
        assertThrows(AccessDeniedException.class, () -> service.get(1L, "other@example.com", Role.REQUESTER));
    }

    @Test
    void assignmentRejectsRequesterRoleTarget() {
        User invalidTarget = new User("target@example.com", "Target", "User", "hash", Role.REQUESTER);
        when(tickets.findById(1L)).thenReturn(Optional.of(ticket));
        when(users.findById(2L)).thenReturn(Optional.of(invalidTarget));
        when(users.findByEmailIgnoreCase("tech@example.com")).thenReturn(Optional.of(technician));

        assertThrows(IllegalArgumentException.class, () -> service.assign(1L, 2L, "tech@example.com", Role.TECHNICIAN));
        verify(tickets, never()).save(any());
    }

    @Test
    void resolvingTicketSetsResolvedTimestampAndRecordsHistory() {
        when(tickets.findById(1L)).thenReturn(Optional.of(ticket));
        when(users.findByEmailIgnoreCase("tech@example.com")).thenReturn(Optional.of(technician));
        when(tickets.save(any(Ticket.class))).thenAnswer(inv -> inv.getArgument(0));

        TicketResponse result = service.changeStatus(1L, TicketStatus.RESOLVED, "tech@example.com", Role.TECHNICIAN);

        assertEquals(TicketStatus.RESOLVED, result.status());
        assertNotNull(result.resolvedAt());
        verify(history).save(any(TicketHistory.class));
    }

    @Test
    void reopeningTicketClearsResolvedTimestamp() {
        ticket.setResolvedAt(java.time.LocalDateTime.now());
        ticket.setStatus(TicketStatus.RESOLVED);
        when(tickets.findById(1L)).thenReturn(Optional.of(ticket));
        when(users.findByEmailIgnoreCase("tech@example.com")).thenReturn(Optional.of(technician));
        when(tickets.save(any(Ticket.class))).thenAnswer(inv -> inv.getArgument(0));

        TicketResponse result = service.changeStatus(1L, TicketStatus.IN_PROGRESS, "tech@example.com", Role.TECHNICIAN);

        assertEquals(TicketStatus.IN_PROGRESS, result.status());
        assertNull(result.resolvedAt());
    }

    @Test
    void requesterDashboardCountsOnlyTheirTickets() {
        when(tickets.findByRequester_EmailIgnoreCaseOrderByCreatedAtDesc("requester@example.com")).thenReturn(List.of(ticket));

        TicketDashboardResponse dashboard = service.dashboard("requester@example.com", Role.REQUESTER);

        assertEquals(1, dashboard.total());
        assertEquals(1, dashboard.open());
        assertEquals(0, dashboard.critical());
        assertEquals(1, dashboard.unassigned());
    }
}
