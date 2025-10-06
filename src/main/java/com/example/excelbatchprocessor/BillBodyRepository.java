// BillBodyRepository.java
package com.example.excelbatchprocessor.repository;
import com.example.excelbatchprocessor.model.BillBody;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillBodyRepository extends JpaRepository<BillBody, Long> {}
