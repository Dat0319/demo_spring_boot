package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "expense_stage")
public class ExpenseStage implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // mã giai đoạn thanh toán con
  private Integer expenseId;

  // refer sang bảng chi phí
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "expenseId", insertable = false, updatable = false)
  private Expense expense;

  // tên giai đoạn
  @NotNull
  @Size(max = 255)
  private String stateName;

  // ngày phát sinh
  private LocalDateTime incidentDate;
  // ngày thanh toán
  private LocalDateTime paymentDate;
  // giá trị phần trăm
  private BigDecimal percentValue;
  // thành tiền
  private BigDecimal money;
  // tiến độ
  private String paymentSchedule;

  // thông tin người tạo và ngày tạo
  @Size(max = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);

  // thông tin người cập nhật và ngày cập nhật
  @Size(max = 50)
  private String updatedBy;

  private LocalDateTime updatedDate;

  // Getters and Setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Integer getExpenseId() {
    return expenseId;
  }

  public void setExpenseId(Integer expenseId) {
    this.expenseId = expenseId;
  }

  public Expense getExpense() {
    return expense;
  }

  public void setExpense(Expense expense) {
    this.expense = expense;
  }

  public String getStateName() {
    return stateName;
  }

  public void setStateName(String stateName) {
    this.stateName = stateName;
  }

  public LocalDateTime getIncidentDate() {
    return incidentDate;
  }

  public void setIncidentDate(LocalDateTime incidentDate) {
    this.incidentDate = incidentDate;
  }

  public LocalDateTime getPaymentDate() {
    return paymentDate;
  }

  public void setPaymentDate(LocalDateTime paymentDate) {
    this.paymentDate = paymentDate;
  }

  public BigDecimal getPercentValue() {
    return percentValue;
  }

  public void setPercentValue(BigDecimal percentValue) {
    this.percentValue = percentValue;
  }

  public BigDecimal getMoney() {
    return money;
  }

  public void setMoney(BigDecimal money) {
    this.money = money;
  }

  public String getPaymentSchedule() {
    return paymentSchedule;
  }

  public void setPaymentSchedule(String paymentSchedule) {
    this.paymentSchedule = paymentSchedule;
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

  public String getUpdatedBy() {
    return updatedBy;
  }

  public void setUpdatedBy(String updatedBy) {
    this.updatedBy = updatedBy;
  }

  public LocalDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(LocalDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }
}
