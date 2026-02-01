package com.Registration.RegisterData.Service;

import java.util.List;

import com.Registration.RegisterData.Entity.UserEntity;

public interface UserService {
    UserEntity register(UserEntity user);
    UserEntity login(String username, String password);
    List<UserEntity> getAllUsers();
    UserEntity updateUser(Long id, UserEntity user);
    void deleteUser(Long id);
}
