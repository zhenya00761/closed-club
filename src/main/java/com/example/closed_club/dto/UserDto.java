package com.example.closed_club.dto;

import jakarta.validation.constraints.NotBlank;

public class UserDto {

  @NotBlank(message = "Имя не должно быть пустым")
  private String fullName;

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }
}
