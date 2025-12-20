package com.orlando.java1.persistence.repositories;

import com.orlando.java1.persistence.entities.UserEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Long> {

    // Este método buscará automáticamente en la DB por el campo 'username'
    Optional<UserEntity> findByUsername(String username);

}