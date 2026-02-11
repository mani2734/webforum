package com.webforum.service;

import com.webforum.entity.Post;
import com.webforum.entity.Topic;
import com.webforum.entity.User;
import com.webforum.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService {

  private final PostRepository postRepository;

  private final TopicService topicService;

  private final UserService userService;

  @Override
  public List<Post> getPostsByTopicId(long topicId) {
    this.topicService.getTopicById(topicId);
    return this.postRepository.findByTopicIdOrderByCreatedAtAsc(topicId);
  }

  @Override
  public Post createPost(long authorId, long topicId, String content) {
    User author = this.userService.getUserById(authorId);
    Topic topic = this.topicService.getTopicById(topicId);

    Post post = new Post();
    post.setAuthor(author);
    post.setTopic(topic);
    post.setContent(content);

    post = this.postRepository.save(post);

    log.info("Post erstellt: {}", post);

    return post;
  }

  @Override
  public Post updatePost(long actorUserId, long postId, String content) {
    Post post = this.postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post konnte nicht gefunden werden"));

    if (!isAdminOrAuthor(actorUserId, post)) {
      throw new RuntimeException("Keine Berechtigung, Beitrag zu bearbeiten");
    }

    post.setContent(content);
    post.setUpdatedAt(LocalDateTime.now());

    post = this.postRepository.save(post);

    log.info("Post geaendert: {}", post);

    return post;
  }

  @Override
  public void deletePost(long actorUserId, long postId) {
    Post post = this.postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post nicht gefunden"));

    if (!isAdminOrAuthor(actorUserId, post)) {
      throw new RuntimeException("Keine Berechtigung, Beitrag zu löschen");
    }
    this.postRepository.delete(post);
    log.info("Post mit id {} geloescht", postId);
  }

  private boolean isAdminOrAuthor(long creatorId, Post post) {
    boolean isCreator = post.getAuthor() != null && post.getAuthor().getId().equals(creatorId);
    boolean isAdmin = this.userService.getUserById(creatorId).isAdmin();
    return isAdmin || isCreator;
  }
}
