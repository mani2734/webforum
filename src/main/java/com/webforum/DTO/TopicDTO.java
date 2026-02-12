package com.webforum.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TopicDTO {

  private Long id;

  private String title;

  private String description;

  private long creatorId;

  private String creatorUsername;
}
