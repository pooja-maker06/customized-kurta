package com.example.kurta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.kurta.model.KurtaOrder;

@Repository   // ✅ Important
public interface KurtaOrderRepository extends JpaRepository<KurtaOrder, Long> {
}