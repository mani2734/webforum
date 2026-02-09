package com.webforum.service;

import com.webforum.entity.User;
import com.webforum.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
@Transactional
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;

  @Override
  public User createUser(String username, String email, String password) {
    User user = new User();
    user.setUsername(username);
    user.setEmail(email);
    user.setPasswordHash(password);
    return this.userRepository.save(user);
  }

  @PostConstruct
  public void test() {
    log.info("User created {}", this.createUser("username", "email", "password"));
    for (User user : this.userRepository.findAll()) {
      log.info("User {}", user.getUsername());
    }
  }
}
