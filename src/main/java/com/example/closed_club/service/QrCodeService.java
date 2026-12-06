package com.example.closed_club.service;

import com.example.closed_club.dto.QrCodeDto;
import com.example.closed_club.dto.UserDto;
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

  public QrCodeDto createQrCode(Integer userId){
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new UserNotFoundException("Пользователь не найден"));
    QrCode qrCode = new QrCode();
    qrCode.setQrCode(UUID.randomUUID());
    qrCode.setUser(user);
    QrCode savedQrCode = qrCodeRepository.save(qrCode);
    return convertToDto(savedQrCode);
  }

  public QrCodeDto getQrCodeByCode(UUID uuid) {
    QrCode qrCode = findQrCodeByCode(uuid);
    return convertToDto(qrCode);
  }

  public QrCodeDto updateQrCode(Integer id){
    QrCode qrCode = findQrCodeById(id);
    qrCode.setQrCode(UUID.randomUUID());
    QrCode updatedQrCode = qrCodeRepository.save(qrCode);
    return convertToDto(updatedQrCode);
  }

  public void deleteQrCode(Integer id) {
    QrCode qrCode = findQrCodeById(id);
    qrCodeRepository.delete(qrCode);
  }


  @Transactional
  public UserDto enterByQrCode(UUID uuid){
    QrCode qrCode = qrCodeRepository.findByQrCodeForUpdate(uuid)
        .orElseThrow(() -> new QrCodeNotFoundException("QrCode не найден"));
    User user = qrCode.getUser();
    qrCode.setQrCode(UUID.randomUUID());
    return new UserDto(user.getId(), user.getFullName());
  }

  private QrCodeDto convertToDto(QrCode qrCode) {
    return new QrCodeDto(
        qrCode.getId(),
        qrCode.getQrCode(),
        qrCode.getUser().getId()
    );
  }

  private QrCode findQrCodeById(Integer id) {
    return qrCodeRepository.findById(id)
        .orElseThrow(() ->
            new QrCodeNotFoundException("QrCode не найден"));
  }

  private QrCode findQrCodeByCode(UUID uuid) {
    return qrCodeRepository.findByQrCode(uuid)
        .orElseThrow(() ->
            new QrCodeNotFoundException("QrCode не найден"));
  }
}
