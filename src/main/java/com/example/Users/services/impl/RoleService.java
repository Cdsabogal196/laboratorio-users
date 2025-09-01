package com.example.Users.services.impl;

import com.example.Users.entities.Rol;
import com.example.Users.repositories.RoleRepository;
import com.example.Users.services.IRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService implements IRoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public List<Rol> listAllRoles() {
        return (List<Rol>) roleRepository.findAll();
    }

    @Override
    public Optional<Rol> findById(Integer id) {
        return roleRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
        roleRepository.deleteById(id);
    }


    @Override
    public Optional<Rol> updateRole(Integer id, Rol roleToUpdate) {
        Optional<Rol> existingRole = roleRepository.findById(id);

        if (!existingRole.isPresent()) {
            return Optional.empty();
        }

        Rol role = existingRole.get();

        // Actualizar campos del rol
        if (roleToUpdate.getName() != null) {
            role.setName(roleToUpdate.getName());
        }

        Rol updatedRole = roleRepository.save(role);
        return Optional.of(updatedRole);
    }

    @Override
    public Rol save(Rol rol) {
        return roleRepository.save(rol);
    }


}