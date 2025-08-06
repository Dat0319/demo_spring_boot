package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "revenue_log")
public class RevenueLog implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // id doanh thu
  private Integer revenueId;

  // refer doanh thu sang bảng doanh thu
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "revenueId", insertable = false, updatable = false)
  private Revenue revenue;

  private Integer oldProcessStatus;
  private Integer newProcessStatus;
  // đóng json log
  private String descriptions;

  // thông tin device
  @Max(50)
  private String platform;

  // thông tin người làm hành động này
  @Max(50)
  private String actionBy;

  @Max(50)
  private String actionName;

  private LocalDateTime actionTime = LocalDateTime.now().plusHours(7);

  // Getters and Setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Integer getRevenueId() {
    return revenueId;
  }

  public void setRevenueId(Integer revenueId) {
    this.revenueId = revenueId;
  }

  public Revenue getRevenue() {
    return revenue;
  }

  public void setRevenue(Revenue revenue) {
    this.revenue = revenue;
  }

  public Integer getOldProcessStatus() {
    return oldProcessStatus;
  }

  public void setOldProcessStatus(Integer oldProcessStatus) {
    this.oldProcessStatus = oldProcessStatus;
  }

  public Integer getNewProcessStatus() {
    return newProcessStatus;
  }

  public void setNewProcessStatus(Integer newProcessStatus) {
    this.newProcessStatus = newProcessStatus;
  }

  public String getDescriptions() {
    return descriptions;
  }

  public void setDescriptions(String descriptions) {
    this.descriptions = descriptions;
  }

  public String getPlatform() {
    return platform;
  }

  public void setPlatform(String platform) {
    this.platform = platform;
  }

  public String getActionBy() {
    return actionBy;
  }

  public void setActionBy(String actionBy) {
    this.actionBy = actionBy;
  }

  public String getActionName() {
    return actionName;
  }

  public void setActionName(String actionName) {
    this.actionName = actionName;
  }

  public LocalDateTime getActionTime() {
    return actionTime;
  }

  public void setActionTime(LocalDateTime actionTime) {
    this.actionTime = actionTime;
  }
}
