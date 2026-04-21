package com.votingapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.votingapp.entity.Poll;
import com.votingapp.request.Vote;
import com.votingapp.service.PollService;

@RestController
@RequestMapping("/api/polls")
public class VoatingAppController {

	@Autowired
	private PollService pollService;

	@PostMapping("/createPoll")
	public Poll createPoll(@RequestBody Poll poll) {
		return pollService.createPoll(poll);

	}

	@GetMapping("/getAllPolls")
	public List<Poll> getAllPolls() {
		return pollService.getAllPolls();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Poll> getPollById(@PathVariable Long id) {
		return pollService.getPollById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());

	}

	@PostMapping("/vote")
	public void vote(@RequestBody Vote vote) {
		pollService.vote(vote.getPollId(), vote.getOptionIndex());

	}

}
