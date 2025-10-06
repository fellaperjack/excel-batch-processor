// src/main/java/com/example/excelbatchprocessor/repository/BillPaymentRepository.java

package com.example.excelbatchprocessor.repository;

import com.example.excelbatchprocessor.model.BillPayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillPaymentRepository extends JpaRepository<BillPayment, Long> {
}