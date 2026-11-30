package com.example.closed_club.dto;

import jakarta.validation.constraints.NotBlank;

public record UserDto(
  Integer id,
  @NotBlank(message = "Имя не должно быть пустым")
  String fullName
  ){}
