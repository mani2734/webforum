package com.webforum.controller;

import com.webforum.DTO.LoginRequest;
import com.webforum.DTO.RegisterRequest;
import com.webforum.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/")
@RequiredArgsConstructor
public class UserController extends Controller {

  private final UserService userService;

  @PostMapping("register")
  @ResponseStatus(HttpStatus.CREATED)
  public long register(@RequestBody RegisterRequest registerRequest) {
    if (registerRequest == null || registerRequest.getUsername() == null || registerRequest.getUsername()
                                                                                           .isBlank() || registerRequest.getEmail() == null || registerRequest.getEmail()
                                                                                                                                                              .isBlank() || registerRequest.getPassword() == null || registerRequest.getPassword()
                                                                                                                                                                                                                                    .isBlank()) {
      throw new RuntimeException("Ungueltige Eingabe");
    }
    return this.userService.createUser(registerRequest.getUsername(), registerRequest.getEmail(), registerRequest.getPassword()).getId();
  }

  @PostMapping("/login")
  @ResponseStatus(HttpStatus.OK)
  public long login(@RequestBody LoginRequest request) {
    return userService.login(request.getUsername(), request.getPassword());
  }
}
