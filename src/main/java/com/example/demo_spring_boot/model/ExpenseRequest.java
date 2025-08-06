package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "expense_request")
public class ExpenseRequest implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // mã yêu cầu cha
  @NotNull private Integer requestId;

  // refer yêu cầu cha sang bảng yêu cầu
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "requestId", insertable = false, updatable = false)
  private Request request;

  // mã yêu cầu chi phí
  private Integer expenseId;

  // refer yêu cầu chi phí sang bảng yêu cầu
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "expenseId", insertable = false, updatable = false)
  private Expense expense;

  // mã trạng thái yêu cầu
  private Integer processStatusId;

  // refer trạng thái phê duyệt sang bảng trạng
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "processStatusId", insertable = false, updatable = false)
  private ProcessStatus processStatus;

  // comment người duyet
  @Size(max = 255)
  private String approverComment;

  // thông tin người tạo và ngày tạo
  @Size(max = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);

  // Getters and Setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public Integer getRequestId() {
    return requestId;
  }

  public void setRequestId(Integer requestId) {
    this.requestId = requestId;
  }

  public Request getRequest() {
    return request;
  }

  public void setRequest(Request request) {
    this.request = request;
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

  public Integer getProcessStatusId() {
    return processStatusId;
  }

  public void setProcessStatusId(Integer processStatusId) {
    this.processStatusId = processStatusId;
  }

  public ProcessStatus getProcessStatus() {
    return processStatus;
  }

  public void setProcessStatus(ProcessStatus processStatus) {
    this.processStatus = processStatus;
  }

  public String getApproverComment() {
    return approverComment;
  }

  public void setApproverComment(String approverComment) {
    this.approverComment = approverComment;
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
}
