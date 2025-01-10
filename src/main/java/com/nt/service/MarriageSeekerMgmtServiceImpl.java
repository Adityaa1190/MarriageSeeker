package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.MarriageSeeker;
import com.nt.repository.IMarriageSeekerRepository;

@Service("MarriageService")
public class MarriageSeekerMgmtServiceImpl implements IMarriageMgmtService {
	
@Autowired
	private IMarriageSeekerRepository msRepo;
	@Override
	public String saveMaariageSeeker(MarriageSeeker seeker) {
		int idValue = msRepo.save(seeker).getMsId();
		return "MarriageSeeker is regesterid with id value"+ idValue;
	}
	@Override
	public MarriageSeeker findMarriageSeekerById(int id) {
		
		return msRepo.findById(id).orElseThrow(()-> new IllegalArgumentException());
	}

}
