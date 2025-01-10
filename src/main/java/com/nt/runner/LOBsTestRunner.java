package com.nt.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.Reader;
import java.time.LocalDateTime;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.MarriageSeeker;
import com.nt.service.IMarriageMgmtService;
@Component
public class LOBsTestRunner implements CommandLineRunner {

	@Autowired
	private IMarriageMgmtService msService;
	@Override
	public void run(String... args) throws Exception {
		//read inputs
		Scanner sc = new Scanner(System.in);
		
		System.out.println("marriage seeker name::");
		String name = sc.next();		
		
		System.out.println("marriage seeker address::");
		String addrs = sc.next();		
		
		System.out.println("marriage seeker indian?::");
		boolean indian = sc.nextBoolean();
		
		System.out.println("marriage seeker DOB (YYYY-MM-ddThh:mm:ss)::");
		String sdob = sc.next();
		
		System.out.println("marriage seeker photo path::");
		sc.nextLine();
		String photoPath = sc.nextLine();
		
		System.out.println("marriage seeker resume file path::");
		String  resumePath= sc.next();
		
		//convert string date value to java.time.LocalDateTime class object
		LocalDateTime dob = LocalDateTime.parse(sdob);
		
		//create byte[] from photo file
		InputStream is = new FileInputStream(photoPath);
		byte[] photoContent = new byte[is.available()];
		photoContent=is.readAllBytes();
		
		//create char[] from resumefile
		File file = new File(resumePath);
		Reader reader = new FileReader(file);
		char[] resumeContent = new char[(int) file.length()];
		reader.read(resumeContent);
		
		//create marriageSeeker object
		MarriageSeeker seeker = new MarriageSeeker(name, addrs, indian, dob, photoContent, resumeContent);
		try {
			String  msg = msService.saveMaariageSeeker(seeker);
			System.out.println(msg);
		}catch (Exception e) {
			e.printStackTrace();
		}
	
	}
}

//
//marriage seeker name::
//aditya
//marriage seeker address::
//hyd
//marriage seeker indian?::
//true
//marriage seeker DOB (YYYY-MM-ddThh:mm:ss)::
//2000-25-08T05:04:44
//marriage seeker photo path::
//C:\\Users\\Admin\\Pictures\\Screenshots
//marriage seeker resume file path::
//C:\\Users\\Admin\\Desktop\\asp.txt