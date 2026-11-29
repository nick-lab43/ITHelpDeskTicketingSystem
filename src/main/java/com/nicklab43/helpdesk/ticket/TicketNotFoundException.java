package com.nicklab43.helpdesk.ticket;
public class TicketNotFoundException extends RuntimeException{public TicketNotFoundException(Long id){super("Ticket not found: "+id);}}
