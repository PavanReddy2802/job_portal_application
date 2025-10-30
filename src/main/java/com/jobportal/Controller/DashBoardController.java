package com.jobportal.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.DTO.ApplicationStatusDTO;
import com.jobportal.DTO.CourseStatusDTO;
import com.jobportal.DTO.JobPostStatusDTO;
import com.jobportal.DTO.SubscriptionStatusDTO;
import com.jobportal.DTO.UserStatusDTO;
import com.jobportal.Service.DashBoardService;

@RestController
@RequestMapping("/api/dashboard")

public class DashBoardController {
	@Autowired
	private DashBoardService dashBoardService;
	
	
	@GetMapping("/jobs")
	public ResponseEntity<JobPostStatusDTO>fetchJobs(){
		return ResponseEntity.ok(dashBoardService.fetechJobStatus());
	}

	@GetMapping("/applications")
	public ResponseEntity<ApplicationStatusDTO>fetchApplication(){
		return ResponseEntity.ok(dashBoardService.fetchApplicationStatus());
	}
	
	@GetMapping("/users")
	public ResponseEntity<UserStatusDTO>fetchUsers(){
		return ResponseEntity.ok(dashBoardService.fetchUsersStatus());
	}
	
	@GetMapping("/courses")
	public ResponseEntity<CourseStatusDTO>getCourseStatus(){
		return ResponseEntity.ok(dashBoardService.fetchCourseStatus());
	}
	
	@GetMapping("/subscriptions")
	public ResponseEntity<SubscriptionStatusDTO>getSubscriptionStatus(){
		return ResponseEntity.ok(dashBoardService.fetchSubscriptionStatus());
	}


}
