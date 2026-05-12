package com.test.user_Authentication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.user_Authentication.model.User;
import com.test.user_Authentication.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private UserRepository repo;

     //register
	 public String register(User user) {
	        if (repo.findByEmail(user.getEmail()) != null) {
	            return "User already exists";
	        }
	        repo.save(user);
	        return "Registered  successfully";
	    }

	 //login

public String login(String email, String password) {
        User user = repo.findByEmail(email);

        if (user == null) {
            return "User not found";
        }

        if (!user.getPassword().equals(password)) {
            return "Wrong password";
        }

        return "Login successful";
    }
}