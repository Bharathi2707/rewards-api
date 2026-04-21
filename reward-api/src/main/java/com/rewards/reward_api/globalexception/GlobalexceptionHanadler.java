package com.rewards.reward_api.globalexception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.rewards.reward_api.exception.EmptyListException;
import com.rewards.reward_api.exception.InvalidAmountException;
import com.rewards.reward_api.exception.InvalidDateException;

@ControllerAdvice
public class GlobalexceptionHanadler {
	
	@ExceptionHandler
	public ResponseEntity<?> invalidDateException(InvalidDateException ex){
		return null;
		
	}
	@ExceptionHandler
	public ResponseEntity<?> invalidAmountException(InvalidAmountException ex){
		return null;
		
	}
	
	
	@ExceptionHandler
	public ResponseEntity<?> emptyListException(EmptyListException ex){
		return null;
		
	}

}
