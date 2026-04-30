package com.example.accessingdatamysql;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

@Table(name = "orders")
public class Order {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Integer id;

  private String orderCode;
  private Integer orderPiece;
  private Double totalPrice;

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }

  public String getOrderCode() { return orderCode; }
  public void setOrderCode(String orderCode) { this.orderCode = orderCode; }

  public Integer getOrderPiece() { return orderPiece; }
  public void setOrderPiece(Integer orderPiece) { this.orderPiece = orderPiece; }

  public Double getTotalPrice() { return totalPrice; }
  public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }
}