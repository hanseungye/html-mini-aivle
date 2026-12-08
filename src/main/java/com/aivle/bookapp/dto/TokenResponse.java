package com.aivle.bookapp.dto;

public record TokenResponse(

        String accessToken,
        String tokenType,
        long expiresIn

) {}