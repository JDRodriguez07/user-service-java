package com.app.user_service.services;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.user_service.models.User;
import com.app.user_service.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;

        initSampleData();
    }

    private void initSampleData() {

        save(new User("1", "Juan", "Rodriguez", "juan@gmail.com", 27, "3206680175", "Calle 20"));
        save(new User("2", "María", "González", "maria@gmail.com", 23, "3158741023", "Carrera 45 #12-30"));
        save(new User("3", "Carlos", "Ramírez", "carlos@gmail.com", 31, "3006574890", "Avenida Boyacá #80-15"));
        save(new User("4", "Luisa", "Fernández", "luisa@gmail.com", 29, "3113459876", "Calle 10 #5-22"));
        save(new User("5", "Andrés", "Martínez", "andres@gmail.com", 34, "3024567891", "Carrera 7 #45-60"));
        save(new User("6", "Camila", "Hernández", "camila@gmail.com", 26, "3201234567", "Transversal 17 #98-12"));

    }

    // Save an user
    public User save(User user) {
        return userRepository.save(user);
    }

    // get user by id
    public User findById(String id) {
        return userRepository.findById(id);
    }

    // get all users
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // get user by name
    public List<User> findByName(String name) {
        return userRepository.findByName(name);
    }

    // Update user
    public User update(User user) {
        return userRepository.update(user);
    }

    public User patch(String id, Map<String, Object> updates) {
        User user = userRepository.findById(id);
        if (user != null) {
            updates.forEach((key, value) -> {
                switch (key) {
                    case "name":
                        user.setName((String) value);
                        break;
                    case "lastName":
                        user.setLastName((String) value);
                        break;
                    case "email":
                        user.setEmail((String) value);
                        break;
                    case "edad":
                        user.setAge((int) value);
                        break;
                    case "telefono":
                        user.setPhone((String) value);
                        break;
                    case "direccion":
                        user.setAddress((String) value);
                        break;
                }
            });
            return userRepository.update(user);
        }
        return null;
    }

    // Delete user
    public void deleteById(String id) {
        userRepository.delete(id);
    }

}
