package com.jobportal.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.Entity.Application;
import com.jobportal.Enum.JobType;

public interface ApplicationRepository extends JpaRepository<Application, Long>{
	
	List<Application>findByJobSeekerEmail(String jobSeekerEmail);
	List<Application>findByRecruiterEmail(String recruiterEmail);
	Optional<Application>findByJobSeekerEmailAndJobId(String jobSeekerEmail, Long jobId);
	List<Application>findByJobTitle(String jobTitle);
	List<Application>findByJobType(JobType jobType);
	Optional<Application>findByCompanyName(String companyName);
	

}
