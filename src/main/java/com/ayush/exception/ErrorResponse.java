package com.ayush.exception;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErrorResponse {

	private Integer status;
	private String message;
	private LocalDateTime dateTime;
}
