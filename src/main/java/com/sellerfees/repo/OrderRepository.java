package com.sellerfees.repo;
import com.sellerfees.model.CustomerOrder; import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<CustomerOrder,Long>{}
