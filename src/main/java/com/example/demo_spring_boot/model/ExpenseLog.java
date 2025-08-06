package com.example.demo_spring_boot.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "expense_log", indexes = {
    @Index(name = "idx_expense_id", columnList = "expenseId")
})
@Getter
@Setter
public class ExpenseLog implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // id chi phí
    private Integer expenseId;

    // tham chiếu tới bảng Expense
    @Transient
    private Expense expense;

    private Integer oldProcessStatus;
    private Integer newProcessStatus;

    // json mô tả log
    @Column(columnDefinition = "TEXT")
    private String descriptions;

    // thông tin thiết bị
    @Column(length = 50)
    private String platform;

    // người thực hiện hành động
    @Column(length = 50)
    private String actionBy;

    @Column(length = 50)
    private String actionName;

    // thời gian thực hiện hành động
    private LocalDateTime actionTime = LocalDateTime.now().plusHours(7);
}
