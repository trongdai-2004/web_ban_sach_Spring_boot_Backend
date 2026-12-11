package vn.tity.web_ban_sach_Spring_boot_Backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;
import vn.tity.web_ban_sach_Spring_boot_Backend.security.JwtResponse;
import vn.tity.web_ban_sach_Spring_boot_Backend.security.LoginRequest;
import vn.tity.web_ban_sach_Spring_boot_Backend.service.AccountService;
import vn.tity.web_ban_sach_Spring_boot_Backend.service.JwtService;
import vn.tity.web_ban_sach_Spring_boot_Backend.service.UserService;

@RestController

@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountService;


    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService  userService;

    @Autowired
    private JwtService  jwtService;




    @CrossOrigin(origins = "*")
    @PostMapping("/register")
    public ResponseEntity<?>registerUser(@Validated @RequestBody User user){
        ResponseEntity<?> response = accountService.registerUser(user);

        return response;
    }


    @GetMapping("/activate")
    public ResponseEntity<?>accountActivation(@RequestParam String email,  @RequestParam String activationCode){
        ResponseEntity<?> response = accountService.accountActivation(email,activationCode);

        return response;
    }

    @PostMapping("/login")
    public ResponseEntity<?>login(@RequestBody LoginRequest loginRequest){

        // xác thực người dùng bằng tên đăng nhập và mật khẩu
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
                    );
            // nếu xác thực thành công, tạo token JWT
            if(authentication.isAuthenticated()){
                final String jwt = jwtService.generateToken(loginRequest.getUsername());
                return ResponseEntity.ok(new JwtResponse(jwt));
            }


        }catch (AuthenticationException e){
        // nếu xác thực không thành công trả về lỗi hoặc thông báo
            return ResponseEntity.badRequest().body("Tên đăng nhập hoặc mật khẩu không chính xác ");
        }

        return ResponseEntity.badRequest().body("xác thực không thành công");
    }


}
