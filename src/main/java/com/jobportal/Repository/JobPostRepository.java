package com.jobportal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobportal.Entity.JobPost;
import com.jobportal.Enum.JobType;


@Repository
public interface JobPostRepository extends JpaRepository<JobPost,Long>{
	List<JobPost>findByPostedBy(String postedBy);
	//List<JobPost>findByRecruiterPostedBy(String recruiterEmail);
	List<JobPost>findByCompanyName(String companyName);
	List<JobPost>findByJobTitle(String jobTitle);
	List<JobPost>findByJobType(JobType jobType);
	List<JobPost>findByJobLocation(String jobLocation);
	List<JobPost>findByRemote(String remote);

}
