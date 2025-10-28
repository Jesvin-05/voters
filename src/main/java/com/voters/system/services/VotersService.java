package com.voters.system.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voters.system.DAO.VotersDAO;
import com.voters.system.dto.Voters;


@Service
public class VotersService {
	@Autowired
	VotersDAO votersDAO;
		public void saveVotersDetails(Voters votersDto) {
			votersDAO.save(votersDto);
		}

		public List<Voters> getVotersDetails() {
			return votersDAO.findAll();
		}

		public Voters getVotersDetailsByID(Integer id) {
			Optional<Voters> votOptional = votersDAO.findById(id);
			return votOptional.get();
			
		}
public Voters updateVotersdetails(Integer id, Voters votersdto) {
	Voters existVoters = votersDAO.findById(id).orElse(null);
	if(existVoters !=null) {
		existVoters.setId(votersdto.getId());
		existVoters.setName(votersdto.getName());
		existVoters.setAge(votersdto.getAge());
		return votersDAO.save(existVoters);
		
	}
	return null;
}

public void deleteRecord(Integer id) {
votersDAO.deleteById(id);
	
}
		
}
