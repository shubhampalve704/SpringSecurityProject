package com.telusko.part29springsecex.service;

import com.telusko.part29springsecex.model.Users;
import com.telusko.part29springsecex.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtService jwtService;


    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    public Users register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return user;
    }
	public String verify(Users user) {
		// TODO Auto-generated method stub
		org.springframework.security.core.Authentication authentication =
				 authManager.authenticate
		(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
	 		if(authentication.isAuthenticated()) 
			return jwtService.generateToken(user.getUsername());
			return "Login Failed";
	}

}
