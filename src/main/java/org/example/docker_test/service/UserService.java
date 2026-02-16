package org.example.docker_test.service;

import lombok.RequiredArgsConstructor;
import org.example.docker_test.model.User;
import org.example.docker_test.repository.UserRepository;

@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User findUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
