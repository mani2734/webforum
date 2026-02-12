package com.webforum.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Post {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ToString.Exclude
  @ManyToOne(fetch = FetchType.LAZY, optional = false) private User author;

  @ToString.Exclude
  @Column(nullable = false) private String content;

  @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();


  private LocalDateTime updatedAt;

  @ManyToOne(fetch = FetchType.LAZY, optional = false) private Topic topic;

}
