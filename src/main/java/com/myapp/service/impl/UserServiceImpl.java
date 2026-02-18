package com.myapp.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myapp.entity.User;
import com.myapp.exception.EmailAlreadyExistsException;
import com.myapp.repo.UserRepo;
import com.myapp.repo.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Integer createUser(User user) {
        CheckEmailAlreadyExists(user.getEmail());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User save = userRepo.save(user);

        return save.getId();
    }

    @Override
    public void CheckEmailAlreadyExists(String email) {
        User byEmail = userRepo.findByEmail(email);
        if (byEmail != null) {
            throw new EmailAlreadyExistsException("Email Already Exitsts");
        }
    }

    @Override
    public User findEmailWithUser(String name) {

        User byEmail = userRepo.findByEmail(name);
        return byEmail;
    }

}
