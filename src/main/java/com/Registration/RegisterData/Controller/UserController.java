package com.Registration.RegisterData.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Registration.RegisterData.Entity.UserEntity;
import com.Registration.RegisterData.Service.UserService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

	@Autowired
	private UserService service;

	@PostMapping("/register")
	public UserEntity register(@RequestBody UserEntity user) {
		return service.register(user);
	}
	
	
	@PostMapping("/login")
	public UserEntity login(@RequestBody Map<String, String> req) {
	    try {
	        return service.login(req.get("username"), req.get("password"));
	    } catch (RuntimeException e) {
	        throw new RuntimeException("Invalid username or password");
	    }
	}
	@GetMapping("/users")
	public List<UserEntity> getAll() {
		return service.getAllUsers();
	}

	@PutMapping("/users/{id}")
	public UserEntity update(@PathVariable Long id, @RequestBody UserEntity user) {
		return service.updateUser(id, user);
	}

	@DeleteMapping("/users/{id}")
	public void delete(@PathVariable Long id) {
		service.deleteUser(id);
	}
}
