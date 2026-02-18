package com.myapp.repo.service;

import com.myapp.entity.User;

public interface UserService {

    Integer createUser(User user);

    void CheckEmailAlreadyExists(String email);

    User findEmailWithUser(String name);

}
