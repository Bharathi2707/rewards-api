package com.rewards.reward_api.dto;

import java.util.Map;

import lombok.Data;
@Data
public class RewardDTO {
	private String customerId;
	private Map<String,Integer> monthlypoints;
	private int totalPoints;
	
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public Map<String, Integer> getMonthlypoints() {
		return monthlypoints;
	}
	public void setMonthlypoints(Map<String, Integer> monthlypoints) {
		this.monthlypoints = monthlypoints;
	}
	public int getTotalPoints() {
		return totalPoints;
	}
	public void setTotalPoints(int totalPoints) {
		this.totalPoints = totalPoints;
	}
	
	

}
