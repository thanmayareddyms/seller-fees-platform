package com.sellerfees.repo;
import com.sellerfees.model.FeeRule; import org.springframework.data.jpa.repository.JpaRepository; import java.util.Optional;
public interface FeeRuleRepository extends JpaRepository<FeeRule,Long>{ Optional<FeeRule> findBySellerIdAndCategory(Long sellerId,String category); }
