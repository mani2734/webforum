package com.webforum.controller;

import com.webforum.DTO.RegisterRequest;
import com.webforum.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/")
@Slf4j
@RequiredArgsConstructor
public class UserController {

  private final UserService userService;

  @PostMapping("register")
  @ResponseStatus(HttpStatus.CREATED)
  public void register(@RequestBody RegisterRequest registerRequest) {
    if (registerRequest == null || registerRequest.getUsername() == null || registerRequest.getEmail() == null || registerRequest.getPassword() == null) {
      throw new RuntimeException("Ungueltige Eingabe");
    }
    this.userService.createUser(registerRequest.getUsername(), registerRequest.getEmail(), registerRequest.getPassword());
  }
}
