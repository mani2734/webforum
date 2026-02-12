package com.webforum.service;

import com.webforum.entity.User;
import com.webforum.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;

  private final PasswordEncoder passwordEncoder;

  private static final String ADMIN = "admin";

  private static final String PW = "admin";


  @Override
  public User createUser(String username, String email, String password) {

    if (this.userRepository.findByUsername(username).isPresent()) {
      throw new RuntimeException("Username bereits vergeben");
    }

    if (this.userRepository.findByEmail(email).isPresent()) {
      throw new RuntimeException("Email bereits vergeben");
    }

    User user = new User();
    user.setUsername(username);
    user.setEmail(email);
    user.setPasswordHash(passwordEncoder.encode(password));
    user = this.userRepository.save(user);
    log.info("User erstellt: {}", user);
    return user;
  }

  @Override
  public User getUserById(long id) {
    return this.userRepository.findById(id).orElseThrow(() -> new RuntimeException("User konnte nicht gefunden werden: " + id));
  }

  @Override
  public long login(String username, String password) {
    if (username == null || username.trim().isEmpty() || password == null) {
      throw new RuntimeException("Ungültige Login-Daten");
    }

    User user = userRepository.findByUsername(username.trim()).orElseThrow(() -> new RuntimeException("Login fehlgeschlagen"));

    if (!passwordEncoder.matches(password, user.getPasswordHash())) {
      throw new RuntimeException("Login fehlgeschlagen");
    }
    return user.getId();
  }

  @Override
  public void elevateAdmin(long userId, String username, String password) {
    if (username == null || username.trim().isEmpty() || password == null) {
      throw new RuntimeException("Ungültige Login-Daten");
    }

    if (username.equals(ADMIN) && password.equals(PW)) {
      User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User konnte nicht gefunden werden"));
      user.setAdmin(true);
      this.userRepository.save(user);
      log.info("User {} + ist jetzt Admin", userId);
    }
  }
}
