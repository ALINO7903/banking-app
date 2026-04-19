package com.alain.quarkus.service;

import com.alain.quarkus.model.User;
import com.alain.quarkus.repository.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    @Transactional
    public User createUser(User user){
        userRepository.persist(user);
        return user;
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findByIdOptional(id);
    }

    public List<User> getAllUsers(){
        return userRepository.listAll();
    }
}