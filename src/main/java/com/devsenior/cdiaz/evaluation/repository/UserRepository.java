package com.devsenior.cdiaz.evaluation.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.devsenior.cdiaz.evaluation.model.entity.User;

public interface UserRepository extends MongoRepository<User, String> {
    
    Optional<User> findByCode(Long code);
}
