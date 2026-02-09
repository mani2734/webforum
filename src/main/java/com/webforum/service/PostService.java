package com.webforum.service;

import com.webforum.entity.Post;

import java.util.List;

public interface PostService {

  List<Post> getPostsByTopicId(long topicId);

  Post createPost(long authorId, long topicId, String content);

  Post updatePost(long actorUserId, long postId, String content);

  void deletePost(long actorUserId, long postId);
}
