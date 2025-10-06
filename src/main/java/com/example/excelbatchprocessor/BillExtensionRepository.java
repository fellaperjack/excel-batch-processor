// src/main/java/com/example/excelbatchprocessor/repository/BillExtensionRepository.java

package com.example.excelbatchprocessor.repository;

import com.example.excelbatchprocessor.model.BillExtension;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillExtensionRepository extends JpaRepository<BillExtension, Long> {
}