package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.StockMovement;

// @Repository
// public interface StockMovementRepo extends JpaRepository<StockMovement, Long> {
// }

@Repository
public interface StockMovementRepo extends JpaRepository<StockMovement, Integer> {
}

