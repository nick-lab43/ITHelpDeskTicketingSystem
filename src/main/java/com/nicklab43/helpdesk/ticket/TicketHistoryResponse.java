package com.nicklab43.helpdesk.ticket;
import java.time.LocalDateTime;
public record TicketHistoryResponse(Long id,String eventType,String previousValue,String newValue,String details,String changedByEmail,LocalDateTime createdAt){static TicketHistoryResponse from(TicketHistory h){return new TicketHistoryResponse(h.getId(),h.getEventType(),h.getPreviousValue(),h.getNewValue(),h.getDetails(),h.getChangedBy()==null?null:h.getChangedBy().getEmail(),h.getCreatedAt());}}
