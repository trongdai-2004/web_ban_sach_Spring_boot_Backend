package vn.tity.web_ban_sach_Spring_boot_Backend.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

public interface UserService extends UserDetailsService {
    public User findByUsername(String username);
}
