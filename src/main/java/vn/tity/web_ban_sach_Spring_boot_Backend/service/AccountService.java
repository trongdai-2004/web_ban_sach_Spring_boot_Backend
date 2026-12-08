package vn.tity.web_ban_sach_Spring_boot_Backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import vn.tity.web_ban_sach_Spring_boot_Backend.dao.UserRepository;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.Message;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

import java.util.UUID;

@Service
public class AccountService {
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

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
        //Gán và gửi thông tin kích hoạt

        user.setActivationCode(generateActivationCode());
        user.setActivated(false);


        // lưu người dùng vào csdl

        User userSuccessfully =  userRepository.save(user);

        // gửi email cho người dùng để họ kích hoạt
        sendActivationEmail(user.getEmail(), user.getActivationCode());

        return ResponseEntity.ok("Đăng ký thành công");
    }

    private String generateActivationCode(){

        // tạo mã ngẫu nhiên
        return UUID.randomUUID().toString();
    }

    private void sendActivationEmail(String email, String activationCode){
        String subject = "kích hoạt tài khoản của bạn tại web bán sách ";
        String text = "Vui lòng sử dụng mã sau để kích hoạt cho tài khoản <"+email+">:<br/> <h1>" +activationCode + "</h1>";

        text+="<br/> Click vào đường link để kích hoạt tài khoản: ";
        String url = "http://localhost:3000/activate/"+email+"/"+activationCode;
        text+=("<br/> <a href ="+url+">"+url+"</> ");
        emailService.sendMessage("ctdai2004cd@gmail.com",  email, subject, text);



    }


    public ResponseEntity <?>accountActivation (String email, String activationCode){
        User user = userRepository.findByEmail(email);

        if(user == null){
            return ResponseEntity.badRequest().body(new Message("người dùng không tồn tại"));
        }
        if(user.isActivated()){
            return ResponseEntity.badRequest().body(new Message("Tài khoản đã được kích hoạt"));
        }

        if(activationCode.equals(user.getActivationCode())){
            user.setActivated(true);
            userRepository.save(user);

            return ResponseEntity.ok("kích hoạt tài khoản thành công!");
        }else {
            return ResponseEntity.badRequest().body(new Message("Mã kích hoạt không chính xác"));
        }



    }


}
