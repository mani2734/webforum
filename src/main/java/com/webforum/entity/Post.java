package com.webforum.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Post {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false) private User author;

  @Column(nullable = false) private String content;

  @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();


  private LocalDateTime updatedAt;

  @ManyToOne(fetch = FetchType.LAZY, optional = false) private Topic topic;

}
