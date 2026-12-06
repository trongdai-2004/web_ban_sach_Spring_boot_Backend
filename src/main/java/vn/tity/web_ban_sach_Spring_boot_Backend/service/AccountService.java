package vn.tity.web_ban_sach_Spring_boot_Backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import vn.tity.web_ban_sach_Spring_boot_Backend.dao.UserRepository;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.Message;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

@Service
public class AccountService {
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    public ResponseEntity <?>registerUser (User user){
            // kiểm tra tên đăng nhập
        if(userRepository.existsByUserName(user.getUserName())){
            return ResponseEntity.badRequest().body(new Message("Tên đăng nhập đã tồn tại"));
        }

        // kiểm tra tên email
        if(userRepository.existsByEmail(user.getEmail())){
            return ResponseEntity.badRequest().body(new Message("Email đã tồn tại đã tồn tại"));
        }

        // mã hóa mật khẩu
        String encryptPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encryptPassword);


        // lưu người dùng vào csdl

        User userSuccessfully =  userRepository.save(user);

        return ResponseEntity.ok("Đăng ký thành công");
    }

}
