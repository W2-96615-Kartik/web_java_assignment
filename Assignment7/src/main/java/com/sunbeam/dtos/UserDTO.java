package com.sunbeam.dtos;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDTO {
	  private int id;
	  
	    @NotBlank
	    @Length(min = 2, max = 60)
	    private String name;
	 
	    @NotBlank
	    @Email
	    private String email;
	    private String addr;
	    private String role;
}