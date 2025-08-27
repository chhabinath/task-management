package com.chhabinath.task_management.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.chhabinath.task_management.dto.LoginDto;
import com.chhabinath.task_management.dto.UserDto;
import com.chhabinath.task_management.entity.User;
import com.chhabinath.task_management.repository.UserRepository;

@Service
public class UserServiceImplementation implements UserService {

	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	private final UserRepository userRepository;

	public UserServiceImplementation(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public void saveUser(UserDto userDto) {
		User user = new User();
		user.setUsername(userDto.getUsername());
		user.setEmail(userDto.getEmail());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		userRepository.save(user);
	}

	@Override
	public User findByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	@Override
	public User validateUser(LoginDto loginDto) {
		User user = userRepository.findByEmail(loginDto.getEmail());
		if (user != null && passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
			return user; // login success
		}
		return null; // login fail
	}

}
