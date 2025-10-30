package com.jobportal.DTO;

public class UserStatusDTO {
	public int totalJobseekers;
	public int totalRecruiters;
	public int totalBlockUsers;
	public int totalPaidUsers;
	
	
	public UserStatusDTO() {}
	public UserStatusDTO(int totalJobseekers,int totalRecruiters,int totalBlockUsers,int totalPaidUsers) {
		this.totalJobseekers = totalJobseekers;
		this.totalRecruiters = totalRecruiters;
		this.totalBlockUsers = totalBlockUsers;
		this.totalPaidUsers = totalPaidUsers;
		
		
	}


}
