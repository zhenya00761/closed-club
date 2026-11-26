package com.example.closed_club.controller;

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
  public QrCode createQrCode(@PathVariable Integer userId) {
    return qrCodeService.createQrCode(userId);
  }

  @GetMapping("/{uuid}")
  public QrCode getQrCodeByUuid(@PathVariable UUID uuid) {
    return qrCodeService.getQrCodeByCode(uuid);
  }

  @PutMapping("/{id}")
  public QrCode updateQrCode(@PathVariable Integer id) {
    return qrCodeService.updateQrCode(id);
  }

  @DeleteMapping("/{id}")
  public void deleteQrCode(@PathVariable Integer id) {
    qrCodeService.deleteQrCode(id);
  }

  @PostMapping("/enter/{uuid}")
  public User enterByQrCode(@PathVariable UUID uuid) {
    return qrCodeService.enterByQrCode(uuid);
  }
}
