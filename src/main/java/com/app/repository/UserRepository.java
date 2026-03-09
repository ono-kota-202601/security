package com.app.repository;

import org.springframework.data.repository.ListCrudRepository;

import com.app.entity.UserEntity;

public interface UserRepository extends ListCrudRepository<UserEntity, Long>{
    boolean existsByEmail(String email);
}
