package com.webforum.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Topic {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false) private String title;

  @Column(nullable = false) private String description;

  @ManyToOne(fetch = FetchType.LAZY) private User creator;

  @OneToMany(mappedBy = "topic", cascade = CascadeType.ALL, orphanRemoval = true) private List<Post> posts = new ArrayList<Post>();

  @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();
}
