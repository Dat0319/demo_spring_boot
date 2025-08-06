package com.example.demo_spring_boot.model;

public enum ApplicationStatusEnum {
  PnLArrived(1), // PNL đã nhận
  BPTC(2); // Bộ phận thủ tục
  private final int value;

  ApplicationStatusEnum(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
