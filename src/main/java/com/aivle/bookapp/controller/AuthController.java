package com.aivle.bookapp.controller;
import com.aivle.bookapp.dto.MemberCreateRequest;
import com.aivle.bookapp.dto.MemberResponse;
import com.aivle.bookapp.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/members")
public class AuthController {
    private final AuthService authService;
    // A-01. 회원가입
    // A-01. 회원가입
    @PostMapping
    public ResponseEntity<MemberResponse> createMember(
            @Valid @RequestBody MemberCreateRequest request
    ) {
        MemberResponse response =
                authService.createMember(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    // A-02. 로그인
    @PostMapping("/login")
    public ResponseEntity<Void> loginMember() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    // A-03. 로그아웃
    @PostMapping("/logout")
    public ResponseEntity<Void> logoutMember() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    // A-04. 내 정보 조회
    @GetMapping("/me")
    public ResponseEntity<Void> getMember() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    // A-05. 내 정보 수정
    @PatchMapping("/me")
    public ResponseEntity<Void> updateMember() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }

    // A-06. JWT 토큰 재발급
    @PostMapping("/refresh")
    public ResponseEntity<Void> refreshToken() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}