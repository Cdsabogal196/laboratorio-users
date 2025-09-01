package com.example.Users.controllers;

import com.example.Users.entities.Rol;
import com.example.Users.services.impl.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/role")
@RequiredArgsConstructor
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping()
    public ResponseEntity<?> listAllRoles() {
        try {
            List<Rol> roleList = roleService.listAllRoles();

            if (roleList.isEmpty()) {
                return new ResponseEntity<>("No roles found", HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(roleList, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving roles", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable("id") Integer id) {
        try {
            Optional<Rol> role = roleService.findById(id);

            if (role.isPresent()) {
                return new ResponseEntity<>(role.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Role not found", HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving Role", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping()
    public ResponseEntity<?> save(@RequestBody Rol rol) {
        try {
            Rol savedRole = roleService.save(rol);
            return new ResponseEntity<>(savedRole, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>("Error saving Role", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRole(@PathVariable("id") Integer id,
                                        @RequestBody Rol role) {
        try {
            Optional<Rol> updateRole = roleService.updateRole(id, role);

            if (updateRole.isPresent()) {
                return new ResponseEntity<>(updateRole.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Role not found", HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>("Error updating Role", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable("id") Integer id) {
        try {
            roleService.deleteById(id);
            return new ResponseEntity<>("Role deleted successfully", HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Role not found", HttpStatus.NOT_FOUND);
        }
    }
}
