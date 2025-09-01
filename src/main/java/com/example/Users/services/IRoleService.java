package com.example.Users.services;


import com.example.Users.entities.Rol;

import java.util.List;
import java.util.Optional;

public interface IRoleService {

	public List<Rol> listAllRoles();
	public Optional<Rol> findById(Integer id);
	public void deleteById(Integer id);
	public Optional<Rol> updateRole(Integer id, Rol roleToUpdate);
	public Rol save(Rol rol);
}
