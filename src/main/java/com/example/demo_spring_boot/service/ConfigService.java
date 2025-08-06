package com.example.demo_spring_boot.service;

import com.example.demo_spring_boot.model.Config;
import com.example.demo_spring_boot.repository.ConfigRepository;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConfigService {

  private final ConfigRepository configRepository;

  public List<Config> getAllConfigs() {
    return configRepository.findAll();
  }

  public Optional<Config> getConfigById(Long id) {
    return configRepository.findById(id);
  }

  public Config createConfig(Config config) {
    return configRepository.save(config);
  }

  public Config updateConfig(Long id, Config updatedConfig) {
    return configRepository
        .findById(id)
        .map(
            existingConfig -> {
              existingConfig.setKey(updatedConfig.getKey());
              existingConfig.setValue(updatedConfig.getValue());
              existingConfig.setDescription(updatedConfig.getDescription());
              return configRepository.save(existingConfig);
            })
        .orElseThrow(() -> new RuntimeException("Config not found"));
  }

  public void deleteConfig(Long id) {
    configRepository.deleteById(id);
  }
}
