package com.example.demo_spring_boot.model;

public enum ExpenseTypesChild {
  YEAR(1),
  QUARTER(2),
  MONTH(3),
  WEEK(4);

  private final int value;

  ExpenseTypesChild(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }

  public static ExpenseTypesChild fromValue(int value) {
    for (ExpenseTypesChild type : values()) {
      if (type.getValue() == value) return type;
    }
    throw new IllegalArgumentException("Invalid ExpenseTypesChild value: " + value);
  }
}
