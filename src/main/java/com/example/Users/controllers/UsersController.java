package com.example.Users.controllers;

import com.example.Users.entities.Users;
import com.example.Users.services.impl.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UsersController {

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        try {
            List<Users> usersList = userService.listAllUsers();

            if (usersList.isEmpty()) {
                return new ResponseEntity<>("No users found", HttpStatus.NO_CONTENT);
            }
            return new ResponseEntity<>(usersList, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving users: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable("id") Integer id) {
        try {
            Optional<Users> user = userService.findById(id);

            if (user.isPresent()) {
                return new ResponseEntity<>(user.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found with id: " + id, HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable("email") String email) {
        try {
            Optional<Users> user = userService.findByEmail(email);

            if (user.isPresent()) {
                return new ResponseEntity<>(user.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found with email: " + email, HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody Users user) {
        try {
            if (userService.existsByEmail(user.getEmail())) {
                return new ResponseEntity<>("Email already exists: " + user.getEmail(), HttpStatus.CONFLICT);
            }

            if (userService.existsByUsername(user.getUsername())) {
                return new ResponseEntity<>("Username already exists: " + user.getUsername(), HttpStatus.CONFLICT);
            }

            Users savedUser = userService.save(user);
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);

        } catch (Exception e) {
            return new ResponseEntity<>("Error creating user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable("id") Integer id,
                                        @RequestBody Users user) {
        try {
            Optional<Users> updatedUser = userService.PutInfoUsers(id, user);

            if (updatedUser.isPresent()) {
                return new ResponseEntity<>(updatedUser.get(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found with id: " + id, HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>("Error updating user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> partialUpdateUser(@PathVariable("id") Integer id,
                                               @RequestBody Users user) {
        try {
            Optional<Users> existingUser = userService.findById(id);

            if (existingUser.isEmpty()) {
                return new ResponseEntity<>("User not found with id: " + id, HttpStatus.NOT_FOUND);
            }

            Users userToUpdate = existingUser.get();

            if (user.getEmail() != null) {
                userToUpdate.setEmail(user.getEmail());
            }
            if (user.getUsername() != null){
                userToUpdate.setUsername(user.getUsername());
            }
            if (user.getPasswordHash() != null) {
                userToUpdate.setPasswordHash(user.getPasswordHash());
            }
            if (user.getRol() != null) {
                userToUpdate.setRol(user.getRol());
            }

            Users updatedUser = userService.save(userToUpdate);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>("Error updating user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable("id") Integer id) {
        try {
            Optional<Users> user = userService.findById(id);

            if (user.isPresent()) {
                userService.deleteById(id);
                return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("User not found with id: " + id, HttpStatus.NOT_FOUND);
            }

        } catch (Exception e) {
            return new ResponseEntity<>("Error deleting user: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}