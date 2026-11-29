package com.nicklab43.helpdesk.ticket;
import jakarta.validation.constraints.NotBlank;import jakarta.validation.constraints.Size;
public record TicketCommentRequest(@NotBlank @Size(max=5000) String content) {}
