package com.example.closed_club.service;

import com.example.closed_club.entity.QrCode;
import com.example.closed_club.entity.User;
import com.example.closed_club.exception.QrCodeNotFoundException;
import com.example.closed_club.exception.UserNotFoundException;
import com.example.closed_club.repository.QrCodeRepository;
import com.example.closed_club.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class QrCodeService {

  private final QrCodeRepository qrCodeRepository;
  private final UserRepository userRepository;

  public QrCodeService(QrCodeRepository qrCodeRepository, UserRepository userRepository) {
    this.qrCodeRepository = qrCodeRepository;
    this.userRepository = userRepository;
  }

  public QrCode createQrCode(Integer userId){
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new UserNotFoundException("Пользователь не найден"));
    QrCode qrCode = new QrCode();
    qrCode.setQrCode(UUID.randomUUID());
    qrCode.setUser(user);
    return qrCodeRepository.save(qrCode);
  }

  public QrCode getQrCodeByCode(UUID uuid){
    return qrCodeRepository
        .findByQrCode(uuid)
        .orElseThrow(
            () -> new QrCodeNotFoundException(
                "QrCode не найден"
            ));
  }

  public QrCode updateQrCode(Integer id){
    QrCode qrCode = qrCodeRepository
        .findById(id)
        .orElseThrow(
        () -> new QrCodeNotFoundException(
            "QrCode не найден"
        ));
    UUID uuid = UUID.randomUUID();
    qrCode.setQrCode(uuid);
    return qrCodeRepository.save(qrCode);
  }

  public void deleteQrCode(Integer id){
    QrCode qrCode = qrCodeRepository
        .findById(id)
        .orElseThrow(
            () -> new QrCodeNotFoundException(
                "QrCode не найден"
            ));
    qrCodeRepository.delete(qrCode);
  }

  @Transactional
  public User enterByQrCode(UUID uuid){
    QrCode qrCode = getQrCodeByCode(uuid);
    User user = qrCode.getUser();
    qrCode.setQrCode(UUID.randomUUID());
    qrCodeRepository.save(qrCode);
    return user;
  }
}
