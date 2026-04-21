package com.rewards.reward_api.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.rewards.reward_api.dto.RewardDTO;
import com.rewards.reward_api.entity.Transaction;
import com.rewards.reward_api.exception.EmptyListException;
import com.rewards.reward_api.exception.InvalidAmountException;
import com.rewards.reward_api.exception.InvalidDateException;

@Service
public class RewardServ {

	public RewardDTO calculateReward(List<Transaction> transaction) {
		if(transaction==null) {
			throw new EmptyListException("Transaction can't be empty");
		}
		
		Map<String, Integer> monthlypoints=new HashMap<>();
		int total=0;
		String customerId = transaction.get(0).getCustomerId();
		for (Transaction tnx: transaction) {
			int points=calculatePoints(tnx.getAmount());
			String month=tnx.getDate().getMonth().toString();
			if(tnx.getDate()==null) {
				throw new InvalidDateException("Transaction Date is Mandatory");
			}
			monthlypoints.put(month, monthlypoints.getOrDefault(month, 0)+ points);
			
			total+=points;
		}
			RewardDTO rewardDTO=new RewardDTO();
			
			rewardDTO.setMonthlypoints(monthlypoints);
			rewardDTO.setCustomerId(customerId);
			rewardDTO.setTotalPoints(total);
		
		return rewardDTO;
	}

	private int calculatePoints(double amount) {
		int points=0;
		if(amount<0) {throw new InvalidAmountException("Amount can't be negative"); }
			

		if(amount>100) {
			points+=(amount-100)*2;
			amount=100;
		}
		if(amount>50) {
			points+=(amount-50);
		}
		return points;
	}

}
