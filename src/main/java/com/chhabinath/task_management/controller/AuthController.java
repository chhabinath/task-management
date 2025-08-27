package com.chhabinath.task_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.chhabinath.task_management.dto.LoginDto;
import com.chhabinath.task_management.dto.UserDto;
import com.chhabinath.task_management.entity.User;
import com.chhabinath.task_management.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller

public class AuthController {

	private final UserService userService;

	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/register")
	public String showRegisterationPage(Model model) {
		model.addAttribute("userDto", new UserDto());
		return "register";
	}

	@PostMapping("/register")
	public String registerUser(@Valid @ModelAttribute("userDto") UserDto userDto, BindingResult result, Model model) {
		if (result.hasErrors()) {
			return "register";
		}
		if (!userDto.isPasswordsMatching()) {
			model.addAttribute("error", "Passwords must match!");
			return "register";
		}
		userService.saveUser(userDto);
		return "redirect:/login";

	}

	@GetMapping("/login")
	public String showLoginForm(Model model) {
		model.addAttribute("loginDto", new LoginDto());
		return "login";
	} 

	@PostMapping("/login")
	public String login(@Valid @ModelAttribute LoginDto loginDto, BindingResult result, HttpSession httpSession,
			Model model) {
		if (result.hasErrors())
			return "login";

		User user = userService.validateUser(loginDto);

		if (user != null) {

			httpSession.setAttribute("user", user);
			return "home";
		} else {
			model.addAttribute("error", "Invalid email or password");
			return "login";
		}

	}

	@GetMapping("/logout")
	public String logout(HttpSession httpSession) {
		httpSession.invalidate();
		return "redirect:/login";
	}
}
