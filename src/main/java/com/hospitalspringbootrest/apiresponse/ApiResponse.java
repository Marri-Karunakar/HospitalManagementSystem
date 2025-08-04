package com.hospitalspringbootrest.apiresponse;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
	private int statusCode;
	private String errorMessages;
	private LocalDateTime timeStamp;
}
