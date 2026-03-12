package com.tabish.staycrew.util;

import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class EmailTemplateUtil {

    public static String loadOtpTemplate(String otp) {
        try {
            ClassPathResource resource =
                    new ClassPathResource("templates/otp-email.html");

            try (InputStream inputStream = resource.getInputStream()) {
                String template = new String(
                        inputStream.readAllBytes(),
                        StandardCharsets.UTF_8
                );

                return template.replace("{{OTP}}", otp);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load OTP email template", e);
        }
    }
}
