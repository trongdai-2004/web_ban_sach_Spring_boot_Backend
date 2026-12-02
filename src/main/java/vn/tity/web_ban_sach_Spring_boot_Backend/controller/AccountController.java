package vn.tity.web_ban_sach_Spring_boot_Backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;
import vn.tity.web_ban_sach_Spring_boot_Backend.service.AccountService;

@RestController

@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountService;
    @PostMapping("/register")
    public ResponseEntity<?>registerUser(@Validated @RequestBody User user){
        ResponseEntity<?> response = accountService.registerUser(user);

        return response;
    }

}
