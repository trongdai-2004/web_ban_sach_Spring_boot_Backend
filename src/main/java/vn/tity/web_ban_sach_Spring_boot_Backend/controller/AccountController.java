package vn.tity.web_ban_sach_Spring_boot_Backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;
import vn.tity.web_ban_sach_Spring_boot_Backend.service.AccountService;

@RestController

@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountService;
    @CrossOrigin(origins = "http://localhost:3000")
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

}
