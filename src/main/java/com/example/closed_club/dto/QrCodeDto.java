package com.example.closed_club.dto;

import java.util.UUID;

public record QrCodeDto (
    Integer id,
    UUID qrCode,
    Integer userId
){}
