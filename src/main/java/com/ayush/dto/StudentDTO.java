package com.ayush.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentDTO {
	@NotBlank(message = "enter your name")
	private String name;
	@NotNull(message = "age is required")
	@Min(value = 18,message = "age must be >=18")
	private Integer age;
	@NotBlank(message = "enter your mail")
	@Email(message = "enter a valid email")
	private String email;
	@NotBlank(message = "enter your collegeName")
	private String collegeName;
}
