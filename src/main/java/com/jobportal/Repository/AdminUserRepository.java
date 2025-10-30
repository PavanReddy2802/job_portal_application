package com.jobportal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobportal.Entity.AdminUser;

@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser, Long>{
	List<AdminUser>findByAdminId(Long adminId);
	List<AdminUser>findByUserId(Long userId);

}
