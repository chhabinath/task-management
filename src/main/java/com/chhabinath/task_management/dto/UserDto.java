package com.chhabinath.task_management.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDto {
	
	@NotBlank(message = "Username is required")
	private String username;
	
	@Email(message  = "Valid email required")
    private String email;
	
	@Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
	
	@NotBlank(message = "Confirm password is required")
    private String confirmPassword;
	
	@AssertTrue(message = "Passwords must match")
	public boolean isPasswordsMatching() {
	    if (password == null || confirmPassword == null) {
	        return false;
	    }
	    return password.equals(confirmPassword);
	}


}
