package com.example.__Mockito;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findById(Long id);
    Optional<User> findByEmailAndStatus(String email, String status);
    User save(User user);


}