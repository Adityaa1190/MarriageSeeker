package com.nt.service;

import com.nt.entity.MarriageSeeker;

public interface IMarriageMgmtService {
	//saving data
	public String saveMaariageSeeker(MarriageSeeker seeker);
	
	public MarriageSeeker findMarriageSeekerById(int id);
	
	
}
