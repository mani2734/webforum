package com.webforum.controller;

public abstract class Controller {

  protected static final String USER_HEADER = "X-User-ID";

  protected long requireUserId(String headerValue) {
    try {
      long id = Long.parseLong(headerValue);
      if (id <= 0) {
        throw new NumberFormatException();
      }
      return id;
    } catch (Exception e) {
      throw new RuntimeException("Header X-User-Id fehlt oder ist ungültig");
    }
  }

  protected boolean isBlank(String s) {
    return s == null || s.trim().isEmpty();
  }
}
