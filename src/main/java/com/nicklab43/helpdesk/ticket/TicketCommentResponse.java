package com.nicklab43.helpdesk.ticket;
import java.time.LocalDateTime;
public record TicketCommentResponse(Long id,Long ticketId,Long authorId,String authorEmail,String content,LocalDateTime createdAt){static TicketCommentResponse from(TicketComment c){return new TicketCommentResponse(c.getId(),c.getTicket().getId(),c.getAuthor().getId(),c.getAuthor().getEmail(),c.getContent(),c.getCreatedAt());}}
