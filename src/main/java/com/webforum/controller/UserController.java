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

  @PostMapping("/elevateAdmin")
  @ResponseStatus(HttpStatus.OK)
  public void elevateAdmin(@RequestHeader(USER_HEADER) String userIdHeader, @RequestBody LoginRequest request) {
    long userId = requireUserId(userIdHeader);
    userService.elevateAdmin(userId, request.getUsername(), request.getPassword());
  }

  @GetMapping("/isAdmin")
  @ResponseStatus(HttpStatus.OK)
  public boolean isAdmin(@RequestHeader(USER_HEADER) String userIdHeader) {
    long userId = requireUserId(userIdHeader);
    return userService.getUserById(userId).isAdmin();
  }
}
