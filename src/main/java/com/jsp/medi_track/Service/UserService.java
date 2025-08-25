package com.jsp.medi_track.Service;

import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.medi_track.Repository.UserRepository;
import com.jsp.medi_track.model.User;

@Service
public class UserService {

	 @Autowired
	    private UserRepository userRepository;

	    private String encrypt(String password) {
	        return Base64.getEncoder().encodeToString(password.getBytes());
	    }

	    public User register(User user) {
	        user.setPassword(encrypt(user.getPassword()));
	        return userRepository.save(user);
	    }
	    
	    public User login(String email, String rawPassword) {
	        User user = userRepository.findByEmail(email);
	        if (user != null) {
	            String encrypted = encrypt(rawPassword);
	            if (user.getPassword().equals(encrypted)) {
	                return user;
	            }
	        }
	        return null;
	    }
}
