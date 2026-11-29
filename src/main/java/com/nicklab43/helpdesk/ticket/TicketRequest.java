package com.nicklab43.helpdesk.ticket;
import jakarta.validation.constraints.NotBlank;import jakarta.validation.constraints.Size;
public record TicketRequest(@NotBlank @Size(max=180) String title,@NotBlank String description,TicketPriority priority){}
