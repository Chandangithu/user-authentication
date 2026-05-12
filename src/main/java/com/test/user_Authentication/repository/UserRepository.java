package com.test.user_Authentication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.user_Authentication.model.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	User findByEmail(String email);
}
