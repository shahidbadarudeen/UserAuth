package com.shahid.user_service.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shahid.user_service.Entity.user_007;
import com.shahid.user_service.dao.UserDAO;

@Service
public class UserService {
	
	@Autowired
	UserDAO userdao;
	
	public List<user_007> getAllUser()
	{
		return userdao.findAll();
	}

}
