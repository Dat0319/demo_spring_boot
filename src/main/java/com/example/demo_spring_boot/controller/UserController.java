package com.example.demo_spring_boot.controller;

import com.example.demo_spring_boot.model.Notification;
import com.example.demo_spring_boot.model.User;
import com.example.demo_spring_boot.repository.NotificationRepository;
import com.example.demo_spring_boot.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

  @Autowired private UserRepository userRepository;
  @Autowired private NotificationRepository notificationRepository;

  // GET all users
  @GetMapping
  public List<User> getAllUsers() {
    return userRepository.findAll();
  }

  // GET user by ID
  @GetMapping("/{id}")
  public ResponseEntity<User> getUserById(@PathVariable Long id) {
    Optional<User> user = userRepository.findById(id);
    return user.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
  }

  // CREATE user
  @PostMapping
  public User createUser(@RequestBody User user) {
    return userRepository.save(user);
  }

  // UPDATE user
  @PutMapping("/{id}")
  public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
    return userRepository
        .findById(id)
        .map(
            user -> {
              user.setName(updatedUser.getName());
              user.setEmail(updatedUser.getEmail());
              return ResponseEntity.ok(userRepository.save(user));
            })
        .orElse(ResponseEntity.notFound().build());
  }

  // DELETE user
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
    if (userRepository.existsById(id)) {
      userRepository.deleteById(id);
      return ResponseEntity.ok().build();
    }
    return ResponseEntity.notFound().build();
  }

  @PostMapping("/{userId}/notifications/{notificationId}")
  public User addNotificationToUser(@PathVariable Long userId, @PathVariable Long notificationId) {
    Optional<User> userOpt = userRepository.findById(userId);
    Optional<Notification> notifOpt = notificationRepository.findById(notificationId);

    if (userOpt.isPresent() && notifOpt.isPresent()) {
      User user = userOpt.get();
      user.getNotifications().add(notifOpt.get());
      return userRepository.save(user);
    }
    throw new RuntimeException("User or Notification not found");
  }
}
