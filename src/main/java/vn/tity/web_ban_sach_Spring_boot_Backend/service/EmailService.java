package vn.tity.web_ban_sach_Spring_boot_Backend.service;

public interface EmailService {

    public void sendMessage(String from, String to, String subject, String text);

}
