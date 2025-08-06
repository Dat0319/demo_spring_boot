package com.example.demo_spring_boot.config;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SwaggerAutoLauncher {

  private static final String SWAGGER_URL = "http://localhost:8080/swagger-ui.html";

//  @PostConstruct
@EventListener(ContextRefreshedEvent.class)
  public void launchSwaggerUI() {
    if (Desktop.isDesktopSupported()) {
      try {
        Desktop.getDesktop().browse(new URI(SWAGGER_URL));
      } catch (IOException | URISyntaxException e) {
        System.err.println("Failed to open Swagger UI automatically: " + e.getMessage());
      }
    } else {
      System.out.println("Swagger UI is available at: " + SWAGGER_URL);
    }
  }
}
