package com.nicklab43.helpdesk.ticket;
public record TicketDashboardResponse(long total,long open,long inProgress,long resolved,long closed,long critical,long high,long unassigned) {}