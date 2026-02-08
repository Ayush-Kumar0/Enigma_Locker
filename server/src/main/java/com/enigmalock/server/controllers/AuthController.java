package com.enigmalock.server.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import com.enigmalock.server.services.AuthService;

@Controller
public class AuthController
{
	@Autowired
	AuthService authService;
	
	@PostMapping("/auth/verify")
	public boolean verify(UUID uid,String password) {
		if(authService.verify(uid, password)) {
			return true;
		} else {
			return false;
		}
	}
	
	@PostMapping("/auth/setPassword")
	public boolean setPassword(UUID uid,String password) {
		if(authService.setPassword(uid, password)) 
			return true;
		else
			return false;
	}
	
	@PostMapping("/auth/setPassword")
	public boolean updatePassword(UUID uid,String password,String newPassword) {
		if(authService.updatePassword(uid, password, newPassword))
			return true;
		else
			return false;
	}
}
