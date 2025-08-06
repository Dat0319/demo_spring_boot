package com.example.demo_spring_boot.constants;

public final class TABS {

  private TABS() {}

  public static class EXPENSE {
    public static final String BUDGET = "EXPENSE_BUDGET";
    public static final String CONTRACT_MANAGEMENT = "EXPENSE_CONTRACT_MANAGEMENT";
    public static final String PAYMENT_PROFILE = "EXPENSE_PAYMENT_PROFILE";
    public static final String SENDING_PLAN = "EXPENSE_SENDING_PLAN";
    public static final String DIRECTOR_APPROVAL = "EXPENSE_DIRECTOR_APPROVAL";
    public static final String REAL_UPDATE = "EXPENSE_REAL_UPDATE";
    public static final String REPORT = "REPORT";
    public static final String CONFIG = "CONFIG";
  }

  public static class EXPENSE_STATUS {
    public static final int NGAN_SACH_PD = 1;
    public static final int HT_KY_HD = 2;
    public static final int HT_BAN_GIAO = 3;
    public static final int HT_NGHIEM_THU = 4;
    public static final int NHAN_DU_HSTT = 5;
    public static final int DA_LAP_KH_CHI = 6;
    public static final int TRINH_PD = 7;
    public static final int DA_PD_CHI = 8;
    public static final int DA_TU_CHOI_CHI = 9;
    public static final int DA_LAP_KH_CHI_2 = 10;
    public static final int DA_CHI = 11;
    public static final int HUY_CHI_NGAN_SACH = 12;
    public static final int HUY_CHI_QUAN_LY_HOP_DONG = 13;
    public static final int HUY_CHI_HO_SO_THANH_TOAN = 14;
    public static final int HUY_CHI_KE_HOACH_CHI = 15;
  }

  public static class REQUEST_STATUS {
    public static final int CHO_PHE_DUYET = 100;
    public static final int DA_PHE_DUYET = 102;
    public static final int DA_TU_CHOI = 103;
  }

  public static class REVENUE {
    public static final String BUDGET = "REVENUE_BUDGET";
    public static final String DEVELOPMENT = "REVENUE_DEVELOPMENT";
    public static final String CONTRACT_MANAGEMENT = "REVENUE_CONTRACT_MANAGEMENT";
    public static final String PROCESS_MANAGEMENT = "REVENUE_PROCESS_MANAGEMENT";
    public static final String REAL_UPDATE = "REVENUE_REAL_UPDATE";
  }

  public static class REVENUE_STATUS {
    public static final int NGAN_SACH_PD = 50;
    public static final int HT_NGHIEM_THU = 51;
    public static final int HOAN_THANH_HSTT = 52;
    public static final int DOI_TAC_NHAN_HSTT_OK = 53;
    public static final int HSTT_DEN_KT_DOI_TAC = 54;
    public static final int KT_DOI_TAC_DA_HEN_THOI_GIAN_THANH_TOAN = 55;
    public static final int DA_NHAN_TIEN = 56;
    public static final int HUY_THU_NGAN_SACH = 57;
    public static final int HUY_THU_TRIEN_KHAI = 58;
    public static final int HUY_THU_HO_SO_THANH_TOAN = 59;
    public static final int HUY_THU_QL_TIEN_DO_THU_TIEN = 60;
  }
}
