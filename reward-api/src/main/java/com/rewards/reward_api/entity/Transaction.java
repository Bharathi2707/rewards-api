package com.rewards.reward_api.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class Transaction {
	
	@NotNull(message="Customer ID can not be empty")
	private String customerId;
	
	@Min(value=0,message="Entered amount should not be below 0")
	private double amount;
	
	
	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate date;
	
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	

}
