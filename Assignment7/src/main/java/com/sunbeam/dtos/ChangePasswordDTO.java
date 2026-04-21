package com.sunbeam.dtos;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ChangePasswordDTO {
	 @NotBlank
	    private String oldPassword;
	 
	    @NotBlank
	    @Length(min = 6, max = 30)
	    private String newPassword;
}