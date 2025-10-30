package com.jobportal.Service;

import java.time.LocalDateTime;
import java.util.List;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.Entity.AdminUser;
import com.jobportal.Repository.AdminUserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminUserService {
	//@Autowired
	private AdminUserRepository adminRepo;
	
	
	
	public AdminUser performAction(AdminUser dto) {
		
		AdminUser admin = new AdminUser();
		admin.setAdminId(dto.getAdminId());
		admin.setUserId(dto.getUserId());
		admin.setAction(dto.getAction());
		admin.setTimeStamp(LocalDateTime.now());
		
		return adminRepo.save(admin);
		
	}
	
	public List<AdminUser>getactionsByAdmin(Long adminId){
		return adminRepo.findByAdminId(adminId);
	}
	
	public List<AdminUser>getActionsByUser(Long userId){
		return adminRepo.findByUserId(userId);
	}


}
