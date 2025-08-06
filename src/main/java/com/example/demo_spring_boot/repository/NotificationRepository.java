package com.example.demo_spring_boot.repository;

import com.example.demo_spring_boot.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {}
