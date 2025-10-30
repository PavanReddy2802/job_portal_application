/*
 * package com.jobportal.Security;
 * 
 * import org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.Configuration; import
 * org.springframework.security.authentication.AuthenticationManager; import
 * org.springframework.security.config.annotation.authentication.configuration.
 * AuthenticationConfiguration; import
 * org.springframework.security.config.annotation.web.builders.HttpSecurity;
 * import org.springframework.security.config.annotation.web.configuration.
 * EnableWebSecurity; import
 * org.springframework.security.config.http.SessionCreationPolicy; import
 * org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import
 * org.springframework.security.crypto.password.PasswordEncoder; import
 * org.springframework.security.web.SecurityFilterChain;
 * 
 * @Configuration
 * 
 * @EnableWebSecurity public class SecurityConfiguration {
 * 
 * // 1. Defines the Security Filter Chain, replacing
 * WebSecurityConfigurerAdapter
 * 
 * @Bean public SecurityFilterChain securityFilterChain(HttpSecurity http)
 * throws Exception { http // Since this is a REST API (Job Portal), disable
 * Cross-Site Request Forgery (CSRF) .csrf().disable()
 * 
 * // Set session management to stateless (no session cookies) for token-based
 * authentication .sessionManagement()
 * .sessionCreationPolicy(SessionCreationPolicy.STATELESS) .and()
 * 
 * // Define authorization rules .authorizeHttpRequests() // Allow
 * unauthenticated access to the list of public API endpoints .antMatchers(
 * "/api/auth/**", // Login/Register endpoints "/api/job_Seekers/**",
 * "/api/recruiters/**", "/api/jobPost/**", "/api/applications/**",
 * "/api/admins/**", "/api/notifications/**", "/api/upload/**",
 * "/api/payment/**", "/api/dashboard/**" ).permitAll() // Require
 * authentication for any request not listed above
 * .anyRequest().authenticated();
 * 
 * // **NOTE:** If using JWT, you would add your custom JwtAuthenticationFilter
 * here using .addFilterBefore(...)
 * 
 * return http.build(); }
 * 
 * // 2. Defines the PasswordEncoder Bean for hashing passwords
 * 
 * @Bean public PasswordEncoder passwordEncode() { return new
 * BCryptPasswordEncoder(); }
 * 
 * // 3. Exposes the AuthenticationManager for use in login controllers
 * 
 * @Bean public AuthenticationManager
 * authenticationManager(AuthenticationConfiguration config) throws Exception {
 * return config.getAuthenticationManager(); } }
 */