package com.jobportal.Service;

import org.springframework.stereotype.Service;

import com.jobportal.DTO.ApplicationStatusDTO;
import com.jobportal.DTO.CourseStatusDTO;
import com.jobportal.DTO.JobPostStatusDTO;
import com.jobportal.DTO.SubscriptionStatusDTO;
import com.jobportal.DTO.UserStatusDTO;

@Service
public class DashBoardService {
	
	public JobPostStatusDTO fetechJobStatus() {
		JobPostStatusDTO jobs = new JobPostStatusDTO();
		
		   jobs.totalJobs = 120;
		    jobs.totalInternships = 70;
		    jobs.totalPartTimeJobs = 70;
		    jobs.totalFullTimeJobs = 50;
		    jobs.totalContractualJobs = 50;
		    jobs.totalFreelanceJobs = 50;
		
		return jobs;
		
	}
	
	public ApplicationStatusDTO fetchApplicationStatus() {
		
		ApplicationStatusDTO applicant = new ApplicationStatusDTO();
		
		 applicant.totalApplications = 500;
		    applicant.totalShortlisted = 100;
		    applicant.totalRejected = 150;
		    applicant.totalPending = 200;
		
		return applicant;
		
	}
	
	public UserStatusDTO fetchUsersStatus() {
		
		UserStatusDTO users = new UserStatusDTO();
		
		users.totalJobseekers = 10000;
	    users.totalRecruiters = 500;
	    users.totalBlockUsers = 1000;
	    users.totalPaidUsers = 500;
		
		return users;
	}
	
	public CourseStatusDTO fetchCourseStatus() {
		CourseStatusDTO dto = new CourseStatusDTO();
		dto.setTotalCourses(50);
		dto.setActiveCourses(50);
		dto.setInactiveCourses(50);
		return dto;
	}
	
	public SubscriptionStatusDTO fetchSubscriptionStatus() {
		
		SubscriptionStatusDTO sub = new SubscriptionStatusDTO();
		
		sub.setTotalPayments(250);
		sub.setTotalRevenue(10000);
		sub.setPaidUsers(150);
		sub.setActivePlans(100);
		sub.setAverageRevenuePerUser(sub.getTotalRevenue()/sub.getPaidUsers());
		
		return sub; 
	}

}
