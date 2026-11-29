package com.nicklab43.helpdesk.auth;
public record AuthResponse(String token,String tokenType,long expiresIn) {}
