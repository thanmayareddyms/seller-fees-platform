package com.sellerfees.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity @Table(name="customer_orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Seller seller;
 @Column(nullable=false) private String category;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal subtotal;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal fee;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total;
 @Column(nullable=false) private String status;
 @Column(nullable=false,updatable=false) private Instant createdAt;
 protected CustomerOrder(){}
 public CustomerOrder(Seller seller,String category,BigDecimal subtotal,BigDecimal fee){this.seller=seller;this.category=category;this.subtotal=subtotal;this.fee=fee;this.total=subtotal.add(fee);this.status="ACCEPTED";this.createdAt=Instant.now();}
 public Long getId(){return id;} public Long getSellerId(){return seller.getId();} public String getCategory(){return category;} public BigDecimal getSubtotal(){return subtotal;} public BigDecimal getFee(){return fee;} public BigDecimal getTotal(){return total;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
}
