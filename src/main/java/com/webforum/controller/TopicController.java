package com.webforum.controller;

import com.webforum.DTO.TopicDTO;
import com.webforum.DTO.TopicRequest;
import com.webforum.entity.Topic;
import com.webforum.service.TopicService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/topic/")
@RequiredArgsConstructor
public class TopicController extends Controller {

  private final TopicService topicService;

  @GetMapping("getAll")
  public List<TopicDTO> getAll() {
    List<Topic> lst = this.topicService.getAllTopics();
    List<TopicDTO> topicDTOS = new ArrayList<>();
    for (Topic topic : lst) {
      topicDTOS.add(mapTopic(topic));
    }
    return topicDTOS;
  }

  @GetMapping("getById/{id}")
  public TopicDTO getById(@PathVariable Long id) {
    return mapTopic(this.topicService.getTopicById(id));
  }

  @PostMapping("create")
  @ResponseStatus(HttpStatus.CREATED)
  public TopicDTO create(@RequestHeader(USER_HEADER) String idHeader, @RequestBody TopicRequest topicRequest) {
    long userId = requireUserId(idHeader);
    validateTopic(topicRequest);
    return mapTopic(this.topicService.createTopic(userId, topicRequest.getTitle().trim(), topicRequest.getDescription().trim()));
  }

  @PutMapping("update/{id}")
  public TopicDTO update(@RequestHeader(USER_HEADER) String idHeader, @PathVariable long id, @RequestBody TopicRequest topicRequest) {
    long userId = requireUserId(idHeader);
    validateTopic(topicRequest);
    return mapTopic(this.topicService.updateTopic(userId, id, topicRequest.getTitle().trim(), topicRequest.getDescription().trim()));
  }

  @DeleteMapping("delete/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@RequestHeader(USER_HEADER) String userIdHeader, @PathVariable long id) {
    long userId = requireUserId(userIdHeader);
    this.topicService.deleteTopic(userId, id);
  }

  private TopicDTO mapTopic(Topic t) {
    TopicDTO dto = new TopicDTO();
    dto.setId(t.getId());
    dto.setTitle(t.getTitle());
    dto.setDescription(t.getDescription());
    dto.setCreatorId(t.getCreator().getId());
    dto.setCreatorUsername(t.getCreator().getUsername());
    return dto;
  }

  private void validateTopic(TopicRequest req) {
    if (req == null || isBlank(req.getTitle()) || isBlank(req.getDescription())) {
      throw new RuntimeException("Titel und Beschreibung dürfen nicht leer sein");
    }
    if (req.getTitle().trim().length() > 150) {
      throw new RuntimeException("Titel ist zu lang (max. 150)");
    }
  }
}
