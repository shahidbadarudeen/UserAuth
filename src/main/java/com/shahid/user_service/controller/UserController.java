package com.shahid.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shahid.user_service.Entity.user_007;
import com.shahid.user_service.Service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	UserService userService;
	@GetMapping("/findAllUser")
	public List<user_007> userDetails()
	{
		return userService.getAllUser();
	}

}
