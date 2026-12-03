package com.example.closed_club.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name="qrcode")
public class QrCode {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;
  @Column(name = "qrcode", nullable = false, unique = true)
  private UUID qrCode;
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

   public QrCode(){
   }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public UUID getQrCode() {
    return qrCode;
  }

  public void setQrCode(UUID qrCode) {
    this.qrCode = qrCode;
  }
}
