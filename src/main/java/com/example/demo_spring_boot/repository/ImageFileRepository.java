package com.example.demo_spring_boot.repository;

import com.example.demo_spring_boot.model.ImageFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageFileRepository extends JpaRepository<ImageFile, Long> {}
