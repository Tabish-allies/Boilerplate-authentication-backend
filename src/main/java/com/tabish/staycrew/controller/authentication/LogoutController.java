package com.tabish.staycrew.controller.authentication;

import com.tabish.staycrew.dto.LogoutRequest;
import com.tabish.staycrew.service.LogoutService;
import com.tabish.staycrew.util.GlobalResponseBo;
import com.tabish.staycrew.util.ResponseBuilder;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/public/authentication")
@RequiredArgsConstructor
public class LogoutController {

    private final LogoutService logoutService;

    @PostMapping("/logout")
    public ResponseEntity<GlobalResponseBo<Object>> logout(
            @RequestBody LogoutRequest logoutRequest,
            HttpServletRequest request) {

        try {
            logoutService.logout(logoutRequest.getRefreshToken());

            return ResponseBuilder.success(
                    "Logout successful",
                    (Object) null,
                    HttpStatus.OK);

        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Logout failed",
                    "LOGOUT_FAILED",
                    request.getRequestURI(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
