package com.example.Users.repositories;

import com.example.Users.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users,Integer>{
    // Buscar usuario por email
    Optional<Users> findByEmail(String email);

    Optional<Users> findByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

    List<Users> findByRolId(Integer id);

    List<Users> findByRol(com.example.Users.entities.Rol rol);
}
