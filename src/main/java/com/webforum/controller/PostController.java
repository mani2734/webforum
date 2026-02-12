package com.webforum.controller;

import com.webforum.DTO.PostDTO;
import com.webforum.DTO.PostRequest;
import com.webforum.entity.Post;
import com.webforum.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/post/")
@RequiredArgsConstructor
public class PostController extends Controller {

  private final PostService postService;

  @GetMapping("getByTopic/{topicId}")
  public List<PostDTO> getByTopic(@PathVariable long topicId) {
    List<PostDTO> postDTOS = new ArrayList<>();
    for (Post post : this.postService.getPostsByTopicId(topicId)) {
      postDTOS.add(mapPost(post));
    }
    return postDTOS;
  }

  @PostMapping("create")
  @ResponseStatus(HttpStatus.CREATED)
  public PostDTO create(@RequestHeader(USER_HEADER) String userIdHeader, @RequestBody PostRequest req) {

    long userId = requireUserId(userIdHeader);
    validatePost(req);
    return mapPost(this.postService.createPost(userId, req.getTopicId(), req.getContent().trim()));
  }

  @PutMapping("update/{postId}")
  public PostDTO update(@RequestHeader(USER_HEADER) String userIdHeader, @PathVariable long postId, @RequestBody PostRequest req) {
    long userId = requireUserId(userIdHeader);
    validatePost(req);
    return mapPost(this.postService.updatePost(userId, postId, req.getContent().trim()));
  }

  @DeleteMapping("delete/{postId}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@RequestHeader(USER_HEADER) String userIdHeader, @PathVariable long postId) {
    long userId = requireUserId(userIdHeader);
    this.postService.deletePost(userId, postId);
  }

  private void validatePost(PostRequest req) {
    if (req == null || isBlank(req.getContent())) {
      throw new RuntimeException("Beitrag darf nicht leer sein");
    }
    if (req.getContent().trim().length() > 5000) {
      throw new RuntimeException("Beitrag ist zu lang (max. 5000)");
    }
  }

  private PostDTO mapPost(Post post) {
    PostDTO dto = new PostDTO();
    dto.setId(post.getId());
    dto.setContent(post.getContent());
    dto.setAuthorId(post.getAuthor().getId());
    dto.setTopicId(post.getTopic().getId());
    dto.setAuthorUsername(post.getAuthor().getUsername());
    return dto;
  }
}

