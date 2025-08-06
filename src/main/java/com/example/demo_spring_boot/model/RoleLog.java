package com.example.demo_spring_boot.model;

import com.example.demo_spring_boot.constants.Constants;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "role_log")
public class RoleLog implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // mã user thực hiện log action
  @NotNull private Integer userId;

  // refer người dùng sang bảng người dùng
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", insertable = false, updatable = false)
  private User user;

  private Integer roleId;

  // refer phân quyền sang bảng phân quyền
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "roleId", insertable = false, updatable = false)
  private Role role;

  // loại log
  @Size(max = 50)
  private String type = Constants.CURD.CREATE; // CREATE, DELETE, UPDATE

  // tên role tại thời điểm log
  @Size(max = 255)
  private String label;

  // mã role tại thời điểm log
  @Size(max = 200)
  private String code;

  // thông tin người tạo và ngày tạo
  // email user thực hiện log
  @Size(max = 50)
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

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getLabel() {
    return label;
  }

  public void setLabel(String label) {
    this.label = label;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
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
