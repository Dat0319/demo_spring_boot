package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "expense")
@Getter
@Setter
public class Expense implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Transient private String tab = "EXPENSE.BUDGET"; // tương ứng TABS.EXPENSE.BUDGET

  private Integer expenseTypeId;

  @Transient private ExpenseType expenseType;

  private Boolean expenseTypeIsManageContract;

  private Integer expenseTypesChildId = ExpenseTypesChild.YEAR.getValue();

  private Integer orgLv3Id;

  private String orgLv3Label;

  private String expenseName;

  private String expenseDesc;

  private Double moneyCost;

  private Integer moneyTotal;

  private LocalDateTime incidentDate;

  @Column(length = 50)
  private String incidentBy;

  private LocalDateTime signContractDate;

  @Column(length = 50)
  private String signContractBy;

  private LocalDateTime deliveryDate;

  @Column(length = 50)
  private String deliveryBy;

  private LocalDateTime acceptanceDate;

  @Column(length = 50)
  private String acceptanceBy;

  private LocalDateTime completeApplicationDate;

  @Column(length = 50)
  private String completeApplicationBy;

  private LocalDateTime paymentDate;

  @Column(length = 50)
  private String paymentBy;

  private LocalDateTime approverDate;

  @Column(length = 50)
  private String approverBy;

  private String approverComment;

  private Integer processStatusId;

  @Transient private ProcessStatus processStatus;

  private Boolean isApproval;

  private Boolean isRequiredPayment;

  private Integer supplyId;

  @Transient private Supplier supplier;

  @Transient private java.util.List<ExpenseStage> expenseStages;

  @Transient private Integer sorted;

  private String note;

  private Integer monthKey =
      Integer.parseInt(
          java.time.LocalDateTime.now()
              .plusHours(7)
              .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMM")));

  private Integer createdAtCheck =
      Integer.parseInt(
          java.time.LocalDateTime.now()
              .plusHours(7)
              .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd")));

  @Column(length = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);
}
