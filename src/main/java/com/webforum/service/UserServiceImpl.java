package com.webforum.service;

import com.webforum.entity.User;
import com.webforum.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
@Transactional
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;

  private final PasswordEncoder passwordEncoder;


  @Override
  public User createUser(String username, String email, String password) {
    User user = new User();
    user.setUsername(username);
    user.setEmail(email);
    user.setPasswordHash(passwordEncoder.encode(password));
    return this.userRepository.save(user);
  }

  @Override
  public User getUserById(long id) {
    return this.userRepository.findById(id).orElseThrow(() -> new RuntimeException("User konnte nicht gefunden werden: " + id));
  }
}
