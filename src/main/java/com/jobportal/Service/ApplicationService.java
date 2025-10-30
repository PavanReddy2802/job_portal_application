package com.jobportal.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.DTO.ApplicationDTO;
import com.jobportal.Entity.Application;
import com.jobportal.Enum.JobType;
import com.jobportal.Enum.Status;
import com.jobportal.Repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ApplicationService {
	@Autowired
	private ApplicationRepository appRepo;
	
	public String apply(ApplicationDTO dto) {
		if(appRepo.findByJobSeekerEmailAndJobId(dto.getJobSeekerEmail(), dto.getJobId()).isPresent()) {
			throw new RuntimeException("You have already applied to this job...");
		}
		
		Application app = new Application();
		app.setJobId(dto.getJobId());
		app.setJobSeekerName(dto.getJobSeekerName());
		app.setJobSeekerEmail(dto.getJobSeekerEmail());
		app.setJobTitle(dto.getJobTitle());
		app.setJobType(dto.getJobType());
		app.setCompanyName(dto.getCompanyName());
		app.setJobCatogory(dto.getJobCatogory());
		app.setJobDescription(dto.getJobDescription());
		app.setRecruiterEmail(dto.getRecruiterEmail());
		app.setStatus(dto.getStatus());
		app.setAppliedAt(LocalDateTime.now());
		
		appRepo.save(app);
		
		return "You Have Successfully Applied to this Job..!";
	}
	
	public List<ApplicationDTO>getByJobSeekerEmail(String jobSeekerEmail) {
		return appRepo.findByJobSeekerEmail(jobSeekerEmail).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<ApplicationDTO>getByRecruiterEmail(String recruiterEmail) {
		return appRepo.findByRecruiterEmail(recruiterEmail).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<ApplicationDTO>getByJobTitle(String jobTitle) {
		return appRepo.findByJobTitle(jobTitle).stream().map(this::mapToDTO).collect(Collectors.toList());
	}
	public List<ApplicationDTO>getByJobType(JobType jobType) {
		return appRepo.findByJobType(jobType).stream().map(this::mapToDTO).collect(Collectors.toList());
	}


	public void updateStatus(Long id, Status status) {
		Application app = appRepo.findById(id).orElseThrow(() -> new RuntimeException("Application Not Found"));
		app.setStatus(status);
		appRepo.save(app);
	}
	
	public ApplicationDTO mapToDTO(Application app) {
		ApplicationDTO dto = new ApplicationDTO();
		dto.setJobId(app.getJobId());
		dto.setJobSeekerEmail(app.getJobSeekerEmail());
		dto.setJobSeekerName(app.getJobSeekerName());
		dto.setCompanyName(app.getCompanyName());
		dto.setJobCatogory(app.getJobCatogory());
		dto.setJobDescription(app.getJobDescription());
		dto.setRecruiterEmail(app.getRecruiterEmail());
		dto.setJobType(app.getJobType());
		dto.setJobTitle(app.getJobTitle());
		dto.setAppliedAt(app.getAppliedAt());
		dto.setStatus(app.getStatus());
		
		return dto;
	}

}
