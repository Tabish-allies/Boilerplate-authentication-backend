package com.tabish.staycrew.controller.authentication;

import com.tabish.staycrew.dto.AuthResponse;
import com.tabish.staycrew.service.OtpAuthenticationService;
import com.tabish.staycrew.util.GlobalResponseBo;
import com.tabish.staycrew.util.ResponseBuilder;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/authentication/otp")
@Slf4j
public class OtpController {

    private final OtpAuthenticationService otpAuthenticationService;

    public OtpController(OtpAuthenticationService otpAuthenticationService) {
        this.otpAuthenticationService = otpAuthenticationService;
    }

    @PostMapping("/send")
    public ResponseEntity<GlobalResponseBo<Object>> sendOtp(
            @RequestParam String email,
            HttpServletRequest request) {

        try {
            otpAuthenticationService.sendOtp(email);
            log.info("OTP sent to email: {}", email);
            return ResponseBuilder.success(
                    "OTP sent successfully",
                    (Object) null,
                    HttpStatus.OK);

        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Failed to send OTP",
                    "OTP_SEND_FAILED",
                    request.getRequestURI(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<GlobalResponseBo<AuthResponse>> verifyOtp(
            @RequestParam String email,
            @RequestParam String otp,
            HttpServletRequest request) {

        try {
            AuthResponse authResponse = otpAuthenticationService.verifyOtp(email, otp);
            log.info("OTP verified for email: {}", email);

            return ResponseBuilder.success(
                    "OTP verified successfully",
                    authResponse,
                    HttpStatus.OK);

        } catch (RuntimeException e) {
            return ResponseBuilder.error(
                    e.getMessage(),
                    "OTP_VERIFICATION_FAILED",
                    request.getRequestURI(),
                    HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Failed to verify OTP",
                    "OTP_VERIFICATION_ERROR",
                    request.getRequestURI(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<GlobalResponseBo<AuthResponse>> refreshToken(
            @jakarta.validation.Valid HttpServletRequest request,
            @org.springframework.web.bind.annotation.RequestBody com.tabish.staycrew.dto.RefreshTokenRequest refreshTokenRequest) {

        try {
            AuthResponse authResponse = otpAuthenticationService.refreshToken(refreshTokenRequest.getToken());
            return ResponseBuilder.success(
                    "Token refreshed successfully",
                    authResponse,
                    HttpStatus.OK);
        } catch (RuntimeException e) {
            return ResponseBuilder.error(
                    e.getMessage(),
                    "TOKEN_REFRESH_FAILED",
                    request.getRequestURI(),
                    HttpStatus.FORBIDDEN);
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Failed to refresh token",
                    "TOKEN_REFRESH_ERROR",
                    request.getRequestURI(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
