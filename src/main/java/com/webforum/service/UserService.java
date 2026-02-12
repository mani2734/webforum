package com.webforum.service;

import com.webforum.entity.User;

public interface UserService {

  public User createUser(String username, String email, String password);

  public User getUserById(long id);

  public long login(String username, String password);

  public void elevateAdmin(long userId, String username, String password);
}
