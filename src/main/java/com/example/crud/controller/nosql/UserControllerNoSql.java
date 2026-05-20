package com.example.crud.controller.nosql;

import com.example.crud.model.User;
import com.example.crud.service.nosql.UserServiceNoSql;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/nosql/users")
public class UserControllerNoSql {
    @Autowired
    private UserServiceNoSql userServiceNoSql;

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userServiceNoSql.createUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userServiceNoSql.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable String id) {
        Optional<User> user = userServiceNoSql.getUserById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable String id, @RequestBody User userDetails) {
        User updatedUser = userServiceNoSql.updateUser(id, userDetails);
        if (updatedUser == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userServiceNoSql.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}