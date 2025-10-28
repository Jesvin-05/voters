package com.voters.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.voters.system.dto.Voters;
import com.voters.system.services.VotersService;

@RestController
@RequestMapping("/vote")

public class VotersController {
	@Autowired
	VotersService votersService;
	@PostMapping("/save")
	public Voters saveVotersDetails(@RequestBody Voters votersDto) {
		votersService.saveVotersDetails(votersDto);
		return votersDto;
	}
	@GetMapping("/get")
	public ResponseEntity<List<Voters>> getVotersDetails(){
		List<Voters> voters = votersService.getVotersDetails();
		return new ResponseEntity<List<Voters>>(voters,HttpStatus.ACCEPTED);
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<Voters> getVotersDetaislByID(@PathVariable Integer id){
		Voters voters = votersService.getVotersDetailsByID(id);
		return new ResponseEntity<Voters>(voters,HttpStatus.ACCEPTED);
	}
	@PutMapping("/update/{id}")
	public Voters updateVotersDetails(@PathVariable Integer id, @RequestBody Voters votersdto) {
		return votersService.updateVotersdetails(id, votersdto);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteRecord(@PathVariable Integer id){
		votersService.deleteRecord(id);
		return new ResponseEntity<String>("Record Deleted Successfully",HttpStatus.ACCEPTED);
	}
	}

