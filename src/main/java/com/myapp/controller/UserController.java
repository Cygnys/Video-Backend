package com.myapp.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.entity.User;
import com.myapp.exception.NameNotFoundException;
import com.myapp.pojo.UserLoginReq;
import com.myapp.repo.service.UserService;
import com.myapp.utils.JWTUtils;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<Integer> resgisterUser(@RequestBody User user) {
        Integer userId = userService.createUser(user);
        return new ResponseEntity<>(userId, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(
            @RequestBody UserLoginReq loginReq) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginReq.getEmail(),
                            loginReq.getPassword()
                    )
            );
        } catch (Exception e) {
            throw new NameNotFoundException("User name or password invalid");
        }

        String token = jwtUtils.genrateToken(loginReq.getEmail());
        User emailWithUser = userService.findEmailWithUser(loginReq.getEmail());
        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("uname", emailWithUser.getUserName());
        return ResponseEntity.ok(response);
    }
}
