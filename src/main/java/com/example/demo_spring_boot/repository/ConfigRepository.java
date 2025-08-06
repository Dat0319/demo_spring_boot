package com.example.demo_spring_boot.repository;

import com.example.demo_spring_boot.model.Config;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfigRepository extends JpaRepository<Config, Long> {
  Optional<Config> findByKey(String key);
}
