package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "request")
public class Request implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  // tiêu đề yêu cầu cha
  @NotNull
  @Size(max = 255)
  private String title;

  // mã trạng thái yêu cầu
  private Integer processStatusId;

  // refer trạng thái phê duyệt sang bảng trạng
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "processStatusId", insertable = false, updatable = false)
  private ProcessStatus processStatus;

  // số lượng yêu cầu chi phí con được gộp
  private Integer countChild;

  // comment phê duyệt
  @Size(max = 255)
  private String approverComment;

  // người phê duyệt
  @Size(max = 50)
  private String approverBy;

  // ngày phê duyệt
  private LocalDateTime approverDate;

  // thông tin người tạo và ngày tạo
  @Size(max = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);
  // Tháng tạo int để partition db và tối ưu performance
  private Integer monthKey =
      Integer.parseInt(
          LocalDateTime.now().plusHours(7).toString().substring(0, 7).replace("-", ""));
  // ngày tạo int để partition db và tối ưu performance
  private Integer createdAtCheck =
      Integer.parseInt(
          LocalDateTime.now().plusHours(7).toString().substring(0, 10).replace("-", ""));
  @Transient private Integer sorted;
  // refer sang một yêu cầu chi phí
  @Transient private ExpenseRequest expenseRequestLatest;

  // refer sang danh sách yêu cầu chi phí
  @OneToMany(mappedBy = "request", fetch = FetchType.LAZY)
  private List<ExpenseRequest> expenseRequests;

  // Getters and Setters
  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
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

  public Integer getCountChild() {
    return countChild;
  }

  public void setCountChild(Integer countChild) {
    this.countChild = countChild;
  }

  public String getApproverComment() {
    return approverComment;
  }

  public void setApproverComment(String approverComment) {
    this.approverComment = approverComment;
  }

  public String getApproverBy() {
    return approverBy;
  }

  public void setApproverBy(String approverBy) {
    this.approverBy = approverBy;
  }

  public LocalDateTime getApproverDate() {
    return approverDate;
  }

  public void setApproverDate(LocalDateTime approverDate) {
    this.approverDate = approverDate;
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

  public Integer getMonthKey() {
    return monthKey;
  }

  public void setMonthKey(Integer monthKey) {
    this.monthKey = monthKey;
  }

  public Integer getCreatedAtCheck() {
    return createdAtCheck;
  }

  public void setCreatedAtCheck(Integer createdAtCheck) {
    this.createdAtCheck = createdAtCheck;
  }

  public Integer getSorted() {
    return sorted;
  }

  public void setSorted(Integer sorted) {
    this.sorted = sorted;
  }

  public ExpenseRequest getExpenseRequestLatest() {
    return expenseRequestLatest;
  }

  public void setExpenseRequestLatest(ExpenseRequest expenseRequestLatest) {
    this.expenseRequestLatest = expenseRequestLatest;
  }

  public List<ExpenseRequest> getExpenseRequests() {
    return expenseRequests;
  }

  public void setExpenseRequests(List<ExpenseRequest> expenseRequests) {
    this.expenseRequests = expenseRequests;
  }
}
