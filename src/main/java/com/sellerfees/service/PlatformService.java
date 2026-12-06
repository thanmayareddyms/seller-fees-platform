package com.sellerfees.service;

import com.sellerfees.api.Requests.*; import com.sellerfees.model.*; import com.sellerfees.repo.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import org.springframework.web.server.ResponseStatusException; import org.springframework.http.HttpStatus;
import java.math.*; import java.util.List;

@Service
public class PlatformService {
 private final SellerRepository sellers; private final FeeRuleRepository rules; private final OrderRepository orders;
 public PlatformService(SellerRepository sellers,FeeRuleRepository rules,OrderRepository orders){this.sellers=sellers;this.rules=rules;this.orders=orders;}
 @Transactional public Seller createSeller(CreateSeller r){if(sellers.existsByEmail(r.email()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");return sellers.save(new Seller(r.name().trim(),r.email().trim().toLowerCase()));}
 public List<Seller> sellers(){return sellers.findAll();}
 @Transactional public FeeRule createRule(CreateFeeRule r){Seller s=sellers.findById(r.sellerId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Seller not found"));String c=r.category().trim().toUpperCase();if(rules.findBySellerIdAndCategory(s.getId(),c).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Rule already exists for seller/category");return rules.save(new FeeRule(s,c,r.percentage(),r.fixedFee()));}
 public List<FeeRule> rules(){return rules.findAll();}
 @Transactional public CustomerOrder createOrder(CreateOrder r){Seller s=sellers.findById(r.sellerId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Seller not found"));String category=r.category().trim().toUpperCase();FeeRule rule=rules.findBySellerIdAndCategory(s.getId(),category).or(()->rules.findBySellerIdAndCategory(s.getId(),"DEFAULT")).orElseThrow(()->new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,"No fee rule for category or DEFAULT"));BigDecimal fee=r.subtotal().multiply(rule.getPercentage()).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP).add(rule.getFixedFee()).setScale(2,RoundingMode.HALF_UP);return orders.save(new CustomerOrder(s,category,r.subtotal().setScale(2,RoundingMode.HALF_UP),fee));}
 public CustomerOrder order(Long id){return orders.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Order not found"));}
 public List<CustomerOrder> orders(){return orders.findAll();}
}
