package com.nicklab43.helpdesk.ticket;
import jakarta.validation.constraints.NotNull;
public record AssignmentRequest(@NotNull Long assigneeId) {}
