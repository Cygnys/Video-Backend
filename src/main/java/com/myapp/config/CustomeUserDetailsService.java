package com.myapp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.myapp.entity.Admin;
import com.myapp.entity.User;
import com.myapp.repo.AdminRepo;
import com.myapp.repo.UserRepo;

@Service
public class CustomeUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AdminRepo adminRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByEmail(username);
        if (user != null) {
            return new CustomUserDetails(user);
        }
        Admin admin = adminRepo.findByUserName(username);
        if (admin != null) {
            return new CustomAdminDetails(admin);
        }
        throw new UsernameNotFoundException("User name not found with  " + username);
    }
}
