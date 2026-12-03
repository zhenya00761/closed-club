package com.example.closed_club.controller;

import com.example.closed_club.dto.QrCodeDto;
import com.example.closed_club.dto.UserDto;
import com.example.closed_club.entity.QrCode;
import com.example.closed_club.entity.User;
import com.example.closed_club.service.QrCodeService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/qr-codes")
public class QrCodeController {

  private final QrCodeService qrCodeService;

  public QrCodeController(QrCodeService qrCodeService) {
    this.qrCodeService = qrCodeService;
  }

  @PostMapping("/users/{userId}")
  public QrCodeDto createQrCode(@PathVariable Integer userId) {
    return qrCodeService.createQrCode(userId);
  }

  @GetMapping("/{uuid}")
  public QrCodeDto getQrCodeByUuid(@PathVariable UUID uuid) {
    return qrCodeService.getQrCodeByCode(uuid);
  }

  @PostMapping("/{id}")
  public QrCodeDto updateQrCode(@PathVariable Integer id) {
    return qrCodeService.updateQrCode(id);
  }

  @DeleteMapping("/{id}")
  public void deleteQrCode(@PathVariable Integer id) {
    qrCodeService.deleteQrCode(id);
  }

  @PostMapping("/enter/{uuid}")
  public UserDto enterByQrCode(@PathVariable UUID uuid) {
    return qrCodeService.enterByQrCode(uuid);
  }
}
