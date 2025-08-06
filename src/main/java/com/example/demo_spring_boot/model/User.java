package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;
  private String username;
  private String email;
  private String password; // hash sha256 before save data
  private Integer age;
  private Integer orgLv;
  private Integer orgLv2;
  private Integer orgLv3;
  private Integer orgLv4;
  private Integer orgLv5;
  private Integer orgLv6;
  private String orgLabel;
  private String orgLabel2;
  private String orgLabel3;
  private String orgLabel4;
  private String orgLabel5;
  private String orgLabel6;
  private LocalDateTime lastLoginAt;
  private LocalDateTime createdAt;

  @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
  private Set<UserNotification> userNotifications = new HashSet<>();

  @ManyToMany
  @JoinTable(
      name = "user_notification",
      joinColumns = @JoinColumn(name = "user_id"),
      inverseJoinColumns = @JoinColumn(name = "notification_id"))
  private Set<Notification> notifications = new HashSet<>();

  public User() {
    this.createdAt = LocalDateTime.now();
  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public Set<UserNotification> getUserNotifications() {
    return userNotifications;
  }

  public void setUserNotifications(Set<UserNotification> userNotifications) {
    this.userNotifications = userNotifications;
  }

  public Set<Notification> getNotifications() {
    return notifications;
  }

  public void setNotifications(Set<Notification> notifications) {
    this.notifications = notifications;
  }
}
