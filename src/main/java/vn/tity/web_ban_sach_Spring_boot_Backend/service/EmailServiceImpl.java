package vn.tity.web_ban_sach_Spring_boot_Backend.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import jakarta.mail.MessagingException;
@Service
public class EmailServiceImpl implements EmailService {


    private JavaMailSender emailSender;


    @Autowired
    public EmailServiceImpl(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }

    @Override
    public void sendMessage(String from, String to, String subject, String text) {
//        MimeMailMessage  có đính kèm file hình ảnh

//        SimpleMailMessage nội dung thông thường
        MimeMessage message = emailSender.createMimeMessage();
        try {
            MimeMessageHelper helper= new MimeMessageHelper(message, true);
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text, true);

        }catch (MessagingException e){
            throw new RuntimeException(e);
        }

        // thực hiện gửi email
        emailSender.send(message);

    }
}
