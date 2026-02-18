package com.myapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.entity.Admin;
import com.myapp.exception.UsernamePasswordInvalidException;
import com.myapp.repo.service.AdminService;
import com.myapp.utils.JWTUtils;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public String loginAdmin(@RequestBody Admin admin) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(admin.getUserName(), admin.getPassword()));
        } catch (Exception e) {
            throw new UsernamePasswordInvalidException("User name or password is invalid");
        }
        return jwtUtils.genrateToken(admin.getUserName());
    }

    @GetMapping("/data")
    public ResponseEntity<String> getData() {
        return new ResponseEntity<>("Welcome To Video Library Project", HttpStatus.OK);
    }

}
