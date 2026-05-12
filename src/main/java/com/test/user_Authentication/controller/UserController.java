package com.test.user_Authentication.controller;
import java.util.List; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.test.user_Authentication.model.User;
import com.test.user_Authentication.repository.UserRepository;
@RestController
@RequestMapping("/auth")
 public class UserController {

        @Autowired
        UserRepository userRepository;

        
        // ✅ REGISTER

        @PostMapping("/register")
        public String register(@RequestBody List<User> user) {

        	userRepository.saveAll(user);

        	return "All users registered successfully ✅";

        }

        // ✅ LOGIN
        @PostMapping("/login")
        public String login(@RequestBody User user) {

            User dbUser = userRepository.	findByEmail(user.getEmail());


         // ✅ check if user exists
             if (dbUser == null) {
                 return "User not found ❌";
             }

             // ✅ check password
             if (!dbUser.getPassword().equals(user.getPassword())) {
                 return "Invalid password ❌";
             }

             return "Login success ✅";
         }

    }

