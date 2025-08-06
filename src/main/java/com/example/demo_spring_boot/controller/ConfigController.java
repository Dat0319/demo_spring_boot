package com.example.demo_spring_boot.controller;

import com.example.demo_spring_boot.model.Config;
import com.example.demo_spring_boot.service.ConfigService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/configs")
@RequiredArgsConstructor
public class ConfigController {

  private final ConfigService configService;

  @GetMapping
  public ResponseEntity<List<Config>> getAllConfigs() {
    return ResponseEntity.ok(configService.getAllConfigs());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Config> getConfigById(@PathVariable Long id) {
    return configService
        .getConfigById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Config> createConfig(@RequestBody Config config) {
    return ResponseEntity.ok(configService.createConfig(config));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Config> updateConfig(@PathVariable Long id, @RequestBody Config config) {
    return ResponseEntity.ok(configService.updateConfig(id, config));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteConfig(@PathVariable Long id) {
    configService.deleteConfig(id);
    return ResponseEntity.noContent().build();
  }
}
