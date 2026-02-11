package com.webforum.service;

import com.webforum.entity.Topic;
import com.webforum.entity.User;
import com.webforum.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class TopicServiceImpl implements TopicService {

  private final TopicRepository topicRepository;

  private final UserService userService;

  @Override
  public List<Topic> getAllTopics() {
    return this.topicRepository.findAll();
  }

  @Override
  public Topic getTopicById(long topicId) {
    return this.topicRepository.findById(topicId).orElseThrow(() -> new RuntimeException("Topic konnte nicht gefunden werden: " + topicId));
  }

  @Override
  public Topic createTopic(long creatorId, String title, String description) {
    User creator = this.userService.getUserById(creatorId);

    Topic topic = new Topic();
    topic.setTitle(title);
    topic.setDescription(description);
    topic.setCreator(creator);

    topic = this.topicRepository.save(topic);

    log.info("Topic erstellt {}", topic);
    return topic;
  }

  @Override
  public Topic updateTopic(long creatorId, long topicId, String title, String description) {
    Topic topic = getTopicById(topicId);

    //Only admin and creator can change a topic
    if (!isAdminOrCreator(creatorId, topic)) {
      throw new RuntimeException("Keine Berechtigung, Topic zu bearbeiten.");
    }

    topic.setTitle(title);
    topic.setDescription(description);

    topic = this.topicRepository.save(topic);

    log.info("Topic geaendert {}", topic);

    return topic;
  }

  @Override
  public void deleteTopic(long creatorId, long topicId) {
    Topic topic = getTopicById(topicId);
    //Only admin and creator can delete a topic
    if (!isAdminOrCreator(creatorId, topic)) {
      throw new RuntimeException("Keine Berechtigung, Topic zu loeschen.");
    }

    this.topicRepository.delete(topic);
    log.info("Topic mit id {} geloescht", topicId);
  }

  private boolean isAdminOrCreator(long creatorId, Topic topic) {
    boolean isCreator = topic.getCreator() != null && topic.getCreator().getId().equals(creatorId);
    boolean isAdmin = this.userService.getUserById(creatorId).isAdmin();
    return isAdmin || isCreator;
  }
}
