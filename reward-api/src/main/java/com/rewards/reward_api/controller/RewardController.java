package com.rewards.reward_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rewards.reward_api.dto.RewardDTO;
import com.rewards.reward_api.entity.Transaction;
import com.rewards.reward_api.service.RewardServ;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {
	
	@Autowired
	private RewardServ rewardServ;
	@PostMapping
	public ResponseEntity<?> getResponse(@RequestBody List<Transaction> transaction){

		RewardDTO t=rewardServ.calculateReward(transaction);
		return ResponseEntity.status(HttpStatus.OK).body(t);
		
	}

}
