package com.tabish.staycrew.service;

import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import com.tabish.staycrew.util.EmailTemplateUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.sendgrid.*;



import java.io.IOException;

@Service
public class EmailAuthenticationService {
    @Value("${sendgrid.api.key}")
    private String apiKey;

    @Value("${sendgrid.from.email}")
    private String fromEmail;

    @Value("${sendgrid.from.name}")
    private String fromName;

    public void sendOtpEmail(String toEmail, String otp) throws IOException {

        Email from = new Email(fromEmail, fromName);
        Email to = new Email(toEmail);
        String subject = "Your OTP Code";

        String htmlBody = EmailTemplateUtil.loadOtpTemplate(otp);

        Content content = new Content(
                "text/html",
                htmlBody
        );

        Mail mail = new Mail(from, subject, to, content);

        SendGrid sg = new SendGrid(apiKey);
        Request request = new Request();
        request.setMethod(Method.POST);
        request.setEndpoint("mail/send");
        request.setBody(mail.build());

        sg.api(request);
    }
}
