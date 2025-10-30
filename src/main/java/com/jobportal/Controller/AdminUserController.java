package com.jobportal.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.Entity.AdminUser;
import com.jobportal.Service.AdminUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminUserController {
	
	@Autowired
	private AdminUserService adminService;
	
	
	@PostMapping("/action")
	public ResponseEntity<AdminUser>performAction(@RequestBody AdminUser dto){
		return ResponseEntity.ok(adminService.performAction(dto));
	}

	@GetMapping("/admin/{adminId}")
	public ResponseEntity<List<AdminUser>>getLogByAdmin(@PathVariable Long adminId){
		return ResponseEntity.ok(adminService.getactionsByAdmin(adminId));
	}
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<AdminUser>>getLogByUser(@PathVariable Long userId){
		return ResponseEntity.ok(adminService.getActionsByUser(userId));
	}

}
