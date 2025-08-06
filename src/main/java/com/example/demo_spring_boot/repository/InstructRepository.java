package com.example.demo_spring_boot.repository;

import com.example.demo_spring_boot.model.Instruct;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructRepository extends JpaRepository<Instruct, Long> {
  List<Instruct> findByTitleContainingIgnoreCase(String title);
}
