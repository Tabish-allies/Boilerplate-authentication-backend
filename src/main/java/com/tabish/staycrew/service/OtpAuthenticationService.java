package com.tabish.staycrew.service;

import com.tabish.staycrew.dto.AuthResponse;
import com.tabish.staycrew.entity.EmailOtp;
import com.tabish.staycrew.entity.RefreshToken;
import com.tabish.staycrew.entity.Role;
import com.tabish.staycrew.entity.User;
import com.tabish.staycrew.repository.EmailOtpRepository;
import com.tabish.staycrew.repository.RefreshTokenRepository;
import com.tabish.staycrew.repository.UserRepository;
import com.tabish.staycrew.util.OtpUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Instant;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class OtpAuthenticationService {

    private final EmailOtpRepository emailOtpRepository;
    private final EmailAuthenticationService emailAuthenticationService;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    public void sendOtp(String email) throws Exception {

        String otp = OtpUtil.generateOtp();

        EmailOtp entity = EmailOtp.builder()
                .email(email)
                .otp(otp)
                .isVerified(false)
                .expiresAt(LocalDateTime.now().plusMinutes(5))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        emailOtpRepository.save(entity);

        emailAuthenticationService.sendOtpEmail(email, otp);
    }

    public AuthResponse verifyOtp(String email, String otp) {
        EmailOtp emailOtp = emailOtpRepository.findTopByEmailOrderByCreatedAtDesc(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (emailOtp.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        if (!emailOtp.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        emailOtp.setIsVerified(true);
        emailOtp.setUpdatedAt(LocalDateTime.now());
        emailOtpRepository.save(emailOtp);

        User user = userRepository.findByEmail(email).orElseGet(() -> {
            User newUser = User.builder()
                    .email(email)
                    .name("Unknown")
                    .isRegCompleted(false)
                    .roles(Collections.singleton(Role.USER))
                    .createdAt(LocalDateTime.now())
                    .updatedAt(LocalDateTime.now())
                    .build();
            return userRepository.save(newUser);
        });

        // Revoke any existing refresh tokens for this user upon new login (optional,
        // but good practice)
        // refreshTokenRepository.deleteByUser(user); // This would require
        // transactional context

        String accessToken = jwtService.generateToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        saveUserRefreshToken(user, refreshToken);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public AuthResponse refreshToken(String refreshToken) {
        return refreshTokenRepository.findByToken(refreshToken)
                .map(token -> {
                    verifyExpiration(token);
                    User user = token.getUser();
                    String accessToken = jwtService.generateToken(user);
                    return AuthResponse.builder()
                            .accessToken(accessToken)
                            .refreshToken(refreshToken)
                            .build();
                }).orElseThrow(() -> new RuntimeException("Refresh token is not in database!"));
    }

    private void verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token was expired. Please make a new signin request");
        }
    }

    private void saveUserRefreshToken(User user, String refreshToken) {
        RefreshToken token = RefreshToken.builder()
                .user(user)
                .token(refreshToken)
                .expiryDate(Instant.now().plusMillis(jwtService.getRefreshTokenValidity()))
                .build();
        refreshTokenRepository.save(token);
    }
}
