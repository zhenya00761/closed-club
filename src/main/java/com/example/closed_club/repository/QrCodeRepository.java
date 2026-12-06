package com.example.closed_club.repository;

import com.example.closed_club.entity.QrCode;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface QrCodeRepository extends JpaRepository<QrCode, Integer> {
  Optional<QrCode> findByQrCode(UUID qrCode);
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("Select q From QrCode q where q.qrCode = :uuid")
  Optional<QrCode> findByQrCodeForUpdate(@Param("uuid") UUID uuid);
}
