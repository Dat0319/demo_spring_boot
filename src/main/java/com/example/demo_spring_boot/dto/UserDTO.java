package com.example.demo_spring_boot.dto;

public class UserDTO {
  private String name;
  private String email;

  // Constructors
  public UserDTO() {}

  public UserDTO(String name, String email) {
    this.name = name;
    this.email = email;
  }

  // Getters & Setters
}
