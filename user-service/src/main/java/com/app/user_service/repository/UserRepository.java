package com.app.user_service.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;
import com.app.user_service.models.User;

@Repository
public class UserRepository {

    private final Map<String, User> dataBase = new HashMap<>();

    // Save an user
    public User save(User user) {
        dataBase.put(user.getId(), user);
        return user;
    }

    // Find user by id
    public User findById(String id) {
        return dataBase.get(id);
    }

    // Find all users
    public List<User> findAll() {
        return new ArrayList<>(dataBase.values());
    }

    // Find users by name
    public List<User> findByName(String name) {
        return dataBase.values().stream()
                .filter(user -> user.getName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    // Delete an user
    public void delete(String id) {
        dataBase.remove(id);
    }

    // Update an user
    public User update(User user) {
        dataBase.put(user.getId(), user);
        return user;
    }

}
