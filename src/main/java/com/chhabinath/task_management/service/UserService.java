package com.chhabinath.task_management.service;

import com.chhabinath.task_management.dto.LoginDto;
import com.chhabinath.task_management.dto.UserDto;
import com.chhabinath.task_management.entity.User;


public interface UserService {

	public void saveUser(UserDto userDto);

//	public User login(String email, String password, HttpSession httpSession);

	public User findByEmail(String email);

	User validateUser(LoginDto loginDto);

}
