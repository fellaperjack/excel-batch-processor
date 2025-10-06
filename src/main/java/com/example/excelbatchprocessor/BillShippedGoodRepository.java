// src/main/java/com/example/excelbatchprocessor/repository/BillShippedGoodRepository.java

package com.example.excelbatchprocessor.repository;

import com.example.excelbatchprocessor.model.BillShippedGood;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillShippedGoodRepository extends JpaRepository<BillShippedGood, Long> {
}