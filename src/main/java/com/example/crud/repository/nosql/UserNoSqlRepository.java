package com.example.crud.repository.nosql;

import com.example.crud.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserNoSqlRepository extends MongoRepository<User, String> {}