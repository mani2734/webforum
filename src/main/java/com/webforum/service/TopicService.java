package com.webforum.service;

import com.webforum.entity.Topic;

import java.util.List;

public interface TopicService {

  public List<Topic> getAllTopics();

  public Topic getTopicById(long topicId);

  public Topic createTopic(long creatorId, String title, String description);

  public Topic updateTopic(long creatorId, long topicId, String title, String description);

  public void deleteTopic(long creatorId, long topicId);

}
