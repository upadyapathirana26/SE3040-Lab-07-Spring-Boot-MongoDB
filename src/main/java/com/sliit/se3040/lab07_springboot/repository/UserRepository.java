package com.sliit.se3040.lab07_springboot.repository;

import com.sliit.se3040.lab07_springboot.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String> {
}