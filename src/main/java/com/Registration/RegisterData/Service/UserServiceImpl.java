package com.Registration.RegisterData.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Registration.RegisterData.Dao.UserRepository;
import com.Registration.RegisterData.Entity.UserEntity;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Register user with hashed password
    @Override
    public UserEntity register(UserEntity user) {
        user.setRole("ADMIN"); // or "USER" based on your requirement
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repo.save(user);
    }

    // Login check with hashed password
    @Override
    public UserEntity login(String username, String password) {
        UserEntity user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Username or password is incorrect");
        }

        return user;
    }

    // Get all users for admin panel
    @Override
    public List<UserEntity> getAllUsers() {
        return repo.findAll();
    }

    // Update user by ID
    @Override
    public UserEntity updateUser(Long id, UserEntity user) {
        UserEntity existingUser = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());

        // Only update password if it is not empty
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        existingUser.setRole(user.getRole());

        return repo.save(existingUser);
    }

    // Delete user by ID
    @Override
    public void deleteUser(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        repo.deleteById(id);
    }
}
