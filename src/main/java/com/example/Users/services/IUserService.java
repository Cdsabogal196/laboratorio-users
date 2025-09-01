package com.example.Users.services;


import com.example.Users.entities.Users;

import java.util.List;
import java.util.Optional;

public interface IUserService {

	public List<Users> listAllUsers();
	public Optional<Users> findById(Integer id);
	public void deleteById(Integer id);
	public Optional<Users> PutInfoUsers(Integer id, Users users);
	public Users save(Users users);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    Optional<Users> findByEmail(String email);

}
