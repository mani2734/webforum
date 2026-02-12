package com.webforum.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ToString.Exclude
  @Column(nullable = false, unique = true) private String username;

  @ToString.Exclude
  @Column(nullable = false, unique = true) private String email;

  @ToString.Exclude
  @Column(nullable = false) private String passwordHash;

  @Column(nullable = false) private boolean isAdmin = false;
}
