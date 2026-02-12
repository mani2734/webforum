package com.webforum.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {

  private long id;

  private long authorId;

  private String content;

  private long topicId;

  private String authorUsername;
}
