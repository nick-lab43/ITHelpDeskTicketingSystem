package com.nicklab43.helpdesk.ticket;

import com.nicklab43.helpdesk.user.User;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ticket_history")
public class TicketHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "changed_by_id")
    private User changedBy;

    @Column(nullable = false, length = 80)
    private String eventType;

    @Column(length = 255)
    private String previousValue;

    @Column(length = 255)
    private String newValue;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String details;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected TicketHistory() {}

    public TicketHistory(Ticket ticket, User changedBy, String eventType,
                        String previousValue, String newValue, String details) {
        this.ticket = ticket;
        this.changedBy = changedBy;
        this.eventType = eventType;
        this.previousValue = previousValue;
        this.newValue = newValue;
        this.details = details;
    }

    @PrePersist
    void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public Ticket getTicket() { return ticket; }
    public User getChangedBy() { return changedBy; }
    public String getEventType() { return eventType; }
    public String getPreviousValue() { return previousValue; }
    public String getNewValue() { return newValue; }
    public String getDetails() { return details; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
