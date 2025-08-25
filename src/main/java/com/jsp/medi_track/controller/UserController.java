package com.jsp.medi_track.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.medi_track.Service.UserService;
import com.jsp.medi_track.model.User;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins="*")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		return userService.register(user);
	}

	public String login(@RequestBody User user) {
		User loggedIn = userService.login(user.getEmail(), user.getPassword());
		if(loggedIn != null)
		{
			return "Login Successful: " + loggedIn.getRole();
		}
		return "Invalid Credentials";
	}
}
