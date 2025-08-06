package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(
    name = "config",
    indexes = {@Index(name = "idx_config_key", columnList = "key")})
public class Config implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(nullable = false)
  private String key;

  @Column(nullable = false)
  private String value;

  private String description;

  @Column(length = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);

  //  // Getters and Setters
  //  public Integer getId() {
  //    return id;
  //  }
  //
  //  public void setId(Integer id) {
  //    this.id = id;
  //  }
  //
  //  public String getKey() {
  //    return key;
  //  }
  //
  //  public void setKey(String key) {
  //    this.key = key;
  //  }
  //
  //  public String getValue() {
  //    return value;
  //  }
  //
  //  public void setValue(String value) {
  //    this.value = value;
  //  }
  //
  //  public String getCreatedBy() {
  //    return createdBy;
  //  }
  //
  //  public void setCreatedBy(String createdBy) {
  //    this.createdBy = createdBy;
  //  }
  //
  //  public LocalDateTime getCreatedDate() {
  //    return createdDate;
  //  }
  //
  //  public void setCreatedDate(LocalDateTime createdDate) {
  //    this.createdDate = createdDate;
  //  }
}
