package com.example.demo_spring_boot.model;

import com.example.demo_spring_boot.constants.TABS;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Yêu cầu thu */
@Entity
@Table(name = "revenue")
public class Revenue implements Serializable {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Transient private String tab = TABS.REVENUE.BUDGET; // Assuming TABS is defined elsewhere
  // mã loại doanh thu
  private Integer revenueTypeId;

  // refer loại doanh thu sang bảng loại doanh thu
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "revenueTypeId", insertable = false, updatable = false)
  private RevenueType revenueType;

  // có quản lý hợp đồng (đi qua bước ql hợp đồng)
  private Boolean revenueTypeIsManageContract;
  // mã khối dữ liệu bên sap tại thời điểm tạo chi phí
  private Integer orgLv3Id;
  // tên khối
  private String orgLv3Label;
  // tên khoản thu
  private String revenueName;
  // diễn giải khoản thu
  private String revenueDesc;
  // giá trị khoản thu
  private BigDecimal revenueMoney;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: số hóa đơn
  private String contactId;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: ngày hóa đơn
  private LocalDateTime contactDate;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: mã khách hàng
  private Integer customerNo;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: PIC
  private String pic;
  // tình trạng hồ sơ
  private Integer applicationStatus = ApplicationStatusEnum.PnLArrived.getValue();
  // diễn giải tình trạng hồ sơ
  private String applicationNote;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: số ngày thanh toán theo hợp đồng
  private BigDecimal paymentNumberFollowContract;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: số ngày quá hạn thanh toán
  private BigDecimal overduePaymentNumber;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: số tiền còn nợ
  private Integer amountOwed;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: nội dung
  private String contactContent;
  // FILE EXCEL KẾ TOÁN UPLOAD LÊN: loại doanh thu
  private String contactRevenueType;
  // ngày dự kiến hoàn thành
  private LocalDateTime expectedCompletionDate;
  // người dự kiến hoàn thành
  private String expectedCompletionBy;
  // ngày diễn ra
  private LocalDateTime incidentDate;
  // người diễn ra
  private String incidentBy;
  // ngày ký hợp đồng
  private LocalDateTime signContractDate;
  // người ký hợp đồng
  private String signContractBy;
  // ngày gửi hồ sơ
  private LocalDateTime deliveryDate;
  // người gửi hồ sơ
  private String deliveryBy;
  // ngày đối tác nhận hồ sơ
  private LocalDateTime acceptanceDate;
  // thông tin đối tác nhận hồ sơ
  private String acceptanceBy;
  // Thời hạn thanh toán (ngày hoàn thành thanh toán)
  private LocalDateTime completeApplicationDate;
  // người hoàn thành thanh toán
  private String completeApplicationBy;
  // thời hạn thanh toán (ngày thanh toán)
  private LocalDateTime paymentDate;
  // người thanh toán
  private String paymentBy;
  // ngày phê duyệt
  private LocalDateTime approverDate;
  // người phê duyệt
  private String approverBy;
  // trạng thái phê duyệt
  private Integer processStatusId;

  // refer trạng thái phê duyệt sang bảng trạng
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "processStatusId", insertable = false, updatable = false)
  private ProcessStatus processStatus;

  // mã trạng thái doanh thu
  private Integer revenueStatus;

  // refer trạng thái doanh thu sang bảng trạng doanh thu
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "revenueStatus", insertable = false, updatable = false)
  private RevenueStatus revenueStatuses;

  @Transient private Integer sorted;
  // bắt buộc thanh toán
  private Boolean isRequiredPayment;
  // ghi chú
  private String note;
  // Tháng tạo int để partition db và tối ưu performance
  private Integer monthKey =
      Integer.parseInt(
          LocalDateTime.now().plusHours(7).toString().substring(0, 7).replace("-", ""));
  // ngày tạo int để partition db và tối ưu performance
  private Integer createdAtCheck =
      Integer.parseInt(
          LocalDateTime.now().plusHours(7).toString().substring(0, 10).replace("-", ""));

  // thông tin người tạo và ngày tạo
  @Size(max = 50)
  private String createdBy;

  private LocalDateTime createdDate = LocalDateTime.now().plusHours(7);
  // Getters and Setters
  // (Add getters and setters for all fields)
}
