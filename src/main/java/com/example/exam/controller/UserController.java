package com.example.exam.controller;

import com.example.exam.entity.Permission;
import com.example.exam.entity.User;
import com.example.exam.repository.PermissionRepository;
import com.example.exam.repository.UserRepository;
import com.example.exam.service.JournalistService;
import com.example.exam.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {
    private final UserService userService;
    private final JournalistService journalistService;



    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        userService.registr(user);
        return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
    }

    @GetMapping("/journalists")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(journalistService.getAll(), HttpStatus.OK);

    }
    @PostMapping("/register-admin")
    public ResponseEntity<?> registerAdmin(@RequestBody User user) {
        userService.registerAdmin(user);
        return new ResponseEntity<>("Admin registered successfully", HttpStatus.CREATED);
    }

}




