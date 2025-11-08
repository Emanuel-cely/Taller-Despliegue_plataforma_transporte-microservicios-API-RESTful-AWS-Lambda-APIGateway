package edu.escuelaing.transport.service;

import edu.escuelaing.transport.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final List<User> users = new ArrayList<>();

    public List<User> getAllUsers() {
        return users;
    }

    public User addUser(User user) {
        if (user.getId() == null) {
            user.setId((long) (users.size() + 1)); // autoincremental
        }
        users.add(user);
        return user;
    }

    public User getUserById(Long id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
