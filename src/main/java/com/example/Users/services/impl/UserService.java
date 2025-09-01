package com.example.Users.services.impl;

import com.example.Users.entities.Users;
import com.example.Users.repositories.UsersRepository;
import com.example.Users.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {

    @Autowired
    private UsersRepository usersRepository;

    @Override
    public List<Users> listAllUsers() {
        return usersRepository.findAll();
    }


    @Override
    public Optional<Users> findById(Integer id) {
        return usersRepository.findById(id);
    }

    @Override
    public void deleteById(Integer id) {
       usersRepository.deleteById(id);
    }

    @Override
    public Optional<Users> PutInfoUsers(Integer id, Users users) {
        Optional<Users> users1 = usersRepository.findById(id);

        if(!users1.isPresent()){
            return null;
        }

        users1.get().setEmail(users.getEmail());
        users1.get().setUsername(users.getUsername());
        users1.get().setPasswordHash(users.getPasswordHash());
        users1.get().setRol(users.getRol());


        usersRepository.save(users1.get());

        return users1;
    }

    @Override
    public Users save(Users users) {
        return usersRepository.save(users);
    }

    @Override
    public boolean existsByEmail(String email) {
        return usersRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return usersRepository.existsByUsername(username);
    }

    @Override
    public Optional<Users> findByEmail(String email) {
        return usersRepository.findByEmail(email);
    }
}
