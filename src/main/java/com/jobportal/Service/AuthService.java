package com.jobportal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobportal.DTO.AuthResponseDTO;
import com.jobportal.DTO.LoginRequestDTO;
import com.jobportal.DTO.UserDTO;
import com.jobportal.Entity.User;
import com.jobportal.Repository.UserRepository;
import com.jobportal.Security.JWTUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private JWTUtil jwtUtil;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
public AuthResponseDTO register(UserDTO dto) {
		
		if(userRepository.findByUserEmail(dto.getUserEmail()).isPresent()) {
			throw new RuntimeException("Emial already exists");
		}
		User user = new User();
		
		user.setUserName(dto.getUserName());
		user.setUserEmail(dto.getUserEmail());
		user.setPassword(passwordEncoder.encode(dto.getPassword()));
		user.setRole(dto.getRole());
		userRepository.save(user);
		
		String token = jwtUtil.generateToken(user);
		return new AuthResponseDTO(token,"User got register");
		
	}
	
	public String login(LoginRequestDTO dto) {
		
		 User user = userRepository.findByUserEmail(dto.getUserEmail()).orElseThrow(() -> new RuntimeException("User not found"));
		 
		 if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
			 
		 
			 throw new RuntimeException("Invalid credentials");
		 }
		 
	  return jwtUtil.generateToken(user);
    }
	
	
}
