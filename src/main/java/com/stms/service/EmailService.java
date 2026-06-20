package com.stms.service;

import com.stms.constants.AppConstants;
import com.stms.entity.EmailLog;
import com.stms.repository.EmailLogRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final EmailLogRepository emailLogRepository;

    /**
     * Sends an email and stores the status into email_logs.
     */
    public void sendEmail(String recipient, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());

            helper.setTo(recipient);
            helper.setSubject(subject);
            helper.setText(body, true);

            mailSender.send(message);

            emailLogRepository.save(EmailLog.builder()
                    .recipient(recipient)
                    .subject(subject)
                    .status(AppConstants.EMAIL_STATUS_SENT)
                    .build());
        } catch (MessagingException ex) {
            emailLogRepository.save(EmailLog.builder()
                    .recipient(recipient)
                    .subject(subject)
                    .status(AppConstants.EMAIL_STATUS_FAILED)
                    .build());
            throw new RuntimeException("Failed to send email", ex);
        }
    }
}

