package com.enigmalock.server.services;

import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public interface AuthService
{
	public boolean verify(UUID uid,String password);
	public boolean setPassword(UUID uid,String password);
	public boolean updatePassword(UUID uid,String password,String newPassword);
}
