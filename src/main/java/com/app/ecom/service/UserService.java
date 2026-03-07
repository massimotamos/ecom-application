package com.app.ecom.service;

/*
    Use of Lombok Annotations.
    https://medium.com/@ByteCodeBlogger/lombok-16-annotations-explained-f97c9f61fabe
 */

import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    //private final List<User> userList = new ArrayList<>();

    //private long nextId = 1L;

    public List<User> fetchAllUsers() {

        return userRepository.findAll();   // Logic to retrieve all users from the database
    }

    public void addUser(User user) {
        //user.setId(nextId++);
        //userList.add(user);
        userRepository.save(user);
    }

    public Optional<User> fetchUser(Long id) {

        /*
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
        */
        return userRepository.findById(id);
    }

    public boolean updateUser(Long id, User updatedUser) {
        /*
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    return true;
                }).orElse(false);
        */
        return userRepository.findById(id)
                .map(existingUser -> {
                    existingUser.setFirstName(updatedUser.getFirstName());
                    existingUser.setLastName(updatedUser.getLastName());
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }
}
