package com.sellerfees.repo;
import com.sellerfees.model.Seller; import org.springframework.data.jpa.repository.JpaRepository;
public interface SellerRepository extends JpaRepository<Seller,Long>{ boolean existsByEmail(String email); }
