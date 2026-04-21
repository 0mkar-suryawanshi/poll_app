package com.votingapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.votingapp.entity.OptionVote;
import com.votingapp.entity.Poll;
import com.votingapp.repository.PollRepository;

@Service
public class PollService {

	@Autowired
	private PollRepository pollRepository;
	
	public Poll createPoll(Poll poll) {
		return pollRepository.save(poll);
	}

	public List<Poll> getAllPolls() {
		return pollRepository.findAll();
	}

	public Optional<Poll> getPollById(Long id) {
		return pollRepository.findById(id);
	}

	public void vote(Long pollId, int optionIndex) {
		//Get Poll from database
		Poll poll = pollRepository.findById(pollId).orElseThrow(()-> new RuntimeException("Poll not found"));
		
		//Get All Options
		List<OptionVote> options = poll.getOptions();
		
		//If index for vote is not valid, throw error
		if(optionIndex < 0 || optionIndex >= options.size()) {
			throw new IllegalArgumentException("Invalid option index");
			}
			
		//Get Selected Option
		OptionVote selectedOption = options.get(optionIndex);
		
		selectedOption.setVoteCount(selectedOption.getVoteCount() + 1);
		
		pollRepository.save(poll);
		
	}

	

}
