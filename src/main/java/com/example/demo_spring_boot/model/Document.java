package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "document")
public class Document implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(length = 2000)
  private String fileName;

  private Long fileSize;

  @Column(length = 2000)
  private String fileUrl;

  @Column(length = 50)
  private String fileType;

  private Boolean isDeleted = false;

  private Integer requestId;

  private Integer requestHistoryId;

  private Integer total;

  private Integer success;

  private Integer fail;

  @Enumerated(EnumType.ORDINAL)
  private FileStatuses fileStatus = FileStatuses.PENDING;

  @Column(length = 2000)
  private String fileErrorMessage;

  @Column(length = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getFileName() {
    return fileName;
  }

  public void setFileName(String fileName) {
    this.fileName = fileName;
  }

  public Long getFileSize() {
    return fileSize;
  }

  public void setFileSize(Long fileSize) {
    this.fileSize = fileSize;
  }

  public String getFileUrl() {
    return fileUrl;
  }

  public void setFileUrl(String fileUrl) {
    this.fileUrl = fileUrl;
  }

  public String getFileType() {
    return fileType;
  }

  public void setFileType(String fileType) {
    this.fileType = fileType;
  }

  public Boolean getDeleted() {
    return isDeleted;
  }

  public void setDeleted(Boolean deleted) {
    isDeleted = deleted;
  }

  public Integer getRequestId() {
    return requestId;
  }

  public void setRequestId(Integer requestId) {
    this.requestId = requestId;
  }

  public Integer getRequestHistoryId() {
    return requestHistoryId;
  }

  public void setRequestHistoryId(Integer requestHistoryId) {
    this.requestHistoryId = requestHistoryId;
  }

  public Integer getTotal() {
    return total;
  }

  public void setTotal(Integer total) {
    this.total = total;
  }

  public Integer getSuccess() {
    return success;
  }

  public void setSuccess(Integer success) {
    this.success = success;
  }

  public Integer getFail() {
    return fail;
  }

  public void setFail(Integer fail) {
    this.fail = fail;
  }

  public FileStatuses getFileStatus() {
    return fileStatus;
  }

  public void setFileStatus(FileStatuses fileStatus) {
    this.fileStatus = fileStatus;
  }

  public String getFileErrorMessage() {
    return fileErrorMessage;
  }

  public void setFileErrorMessage(String fileErrorMessage) {
    this.fileErrorMessage = fileErrorMessage;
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
