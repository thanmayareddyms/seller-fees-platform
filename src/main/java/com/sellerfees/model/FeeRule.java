package com.sellerfees.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity @Table(name="fee_rules", uniqueConstraints=@UniqueConstraint(columnNames={"seller_id","category"}))
public class FeeRule {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="seller_id") private Seller seller;
 @NotBlank @Column(nullable=false) private String category;
 @NotNull @DecimalMin("0.0") @Digits(integer=5,fraction=2) @Column(nullable=false,precision=7,scale=2) private BigDecimal percentage;
 @NotNull @DecimalMin("0.0") @Digits(integer=10,fraction=2) @Column(nullable=false,precision=12,scale=2) private BigDecimal fixedFee;
 protected FeeRule(){}
 public FeeRule(Seller seller,String category,BigDecimal percentage,BigDecimal fixedFee){this.seller=seller;this.category=category.toUpperCase();this.percentage=percentage;this.fixedFee=fixedFee;}
 public Long getId(){return id;} public Seller getSeller(){return seller;} public String getCategory(){return category;} public BigDecimal getPercentage(){return percentage;} public BigDecimal getFixedFee(){return fixedFee;}
}
