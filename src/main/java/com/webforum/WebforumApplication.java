package com.webforum;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"com.webforum.repository"})
public class WebforumApplication {

  public static void main(String[] args) {
    SpringApplication.run(WebforumApplication.class, args);
  }

}
