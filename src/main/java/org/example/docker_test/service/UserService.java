package org.example.docker_test.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.docker_test.model.User;
import org.example.docker_test.repository.UserRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@EnableCaching
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    @Cacheable("users")
    public User findUserById(Long id) {
        log.info("Getting user from db with id: {}", id);
        return userRepository.findById(id).orElse(new User(0L, "Not Found"));
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
