package com.example.Users.repositories;

import com.example.Users.entities.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findAllValidTokensByUserId(@Param("userId") Long userId);

    Optional<Token> findByTokenHash(String token);
}