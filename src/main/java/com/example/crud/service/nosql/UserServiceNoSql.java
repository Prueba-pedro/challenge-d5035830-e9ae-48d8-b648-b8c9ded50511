package com.example.crud.service.nosql;

import com.example.crud.model.User;
import com.example.crud.repository.nosql.UserNoSqlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceNoSql {
    @Autowired
    private UserNoSqlRepository userNoSqlRepository;

    public User createUser(User user) {
        return userNoSqlRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userNoSqlRepository.findAll();
    }

    public Optional<User> getUserById(String id) {
        return userNoSqlRepository.findById(id);
    }

    public User updateUser(String id, User userDetails) {
        Optional<User> optionalUser = userNoSqlRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setName(userDetails.getName());
            user.setEmail(userDetails.getEmail());
            return userNoSqlRepository.save(user);
        }
        return null;
    }

    public void deleteUser(String id) {
        userNoSqlRepository.deleteById(id);
    }
}