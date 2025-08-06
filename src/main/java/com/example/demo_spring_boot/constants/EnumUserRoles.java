package com.example.demo_spring_boot.constants;

public enum EnumUserRoles {
  Chi_ngansach_bp_chuyen_mon(1),
  Chi_qlhd_bp_chuyen_mon(2),
  Chi_qlhd_bp_thu_tuc(3),
  Chi_hs_thanhtoan_bp_thu_tuc(4),
  Chi_khchi_ke_toan(5),
  Chi_duyet_chi_TGD(6),
  Chi_cap_nhat_ke_toan(7),
  Thu_ngan_sach_bp_chuyenmon(50),
  Thu_trienkhai_bp_thutuc(51),
  Thu_hsthanhtoan_bpthutuc(52),
  Thu_qlthu_ketoan(53),
  Thu_qlthu_ttvh(54),
  Thu_capnhat_ketoan(55),
  baocaodongtien(100);

  private final int value;

  EnumUserRoles(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
