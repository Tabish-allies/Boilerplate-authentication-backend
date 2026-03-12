package com.tabish.staycrew.controller;

import com.tabish.staycrew.util.GlobalResponseBo;
import com.tabish.staycrew.util.ResponseBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/test-auth")
    public ResponseEntity<GlobalResponseBo<String>> testAuth() {
        return ResponseBuilder.success(
                "Authentication successful!",
                "You have accessed a protected resource.",
                HttpStatus.OK);
    }
}
