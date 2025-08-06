package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_role")
public class UserRole implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // mã người dùng
  @NotNull private Integer userId;

  // refer người dùng sang bảng người dùng
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", insertable = false, updatable = false)
  private User user;

  // mã phân quyền
  @NotNull private Integer roleId;

  // refer phân quyền sang bảng phân quyền
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "roleId", insertable = false, updatable = false)
  private Role role;

  // mẫu P&L phân quyền
  private String orgsLv2;
  // thông tin người tạo và ngày tạo
  private String createdBy;
  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);
  private Integer createdAtCheck =
      Integer.parseInt(
          LocalDateTime.now().plusHours(7).toString().substring(0, 10).replace("-", ""));

  // Getters and Setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Integer getUserId() {
    return userId;
  }

  public void setUserId(Integer userId) {
    this.userId = userId;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public Integer getRoleId() {
    return roleId;
  }

  public void setRoleId(Integer roleId) {
    this.roleId = roleId;
  }

  public Role getRole() {
    return role;
  }

  public void setRole(Role role) {
    this.role = role;
  }

  public String getOrgsLv2() {
    return orgsLv2;
  }

  public void setOrgsLv2(String orgsLv2) {
    this.orgsLv2 = orgsLv2;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public LocalDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(LocalDateTime createdDate) {
    this.createdDate = createdDate;
  }

  public Integer getCreatedAtCheck() {
    return createdAtCheck;
  }

  public void setCreatedAtCheck(Integer createdAtCheck) {
    this.createdAtCheck = createdAtCheck;
  }
}
