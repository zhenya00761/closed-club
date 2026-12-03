package com.example.closed_club.repository;

import com.example.closed_club.entity.QrCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Integer> {
  Optional<QrCode> findByQrCode(UUID qrCode);
}
