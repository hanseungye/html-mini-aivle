package com.aivle.bookapp.dto;

public record LoginResponse(

        String accessToken,
        String tokenType,
        long expiresIn,
        MemberResponse member

) {}