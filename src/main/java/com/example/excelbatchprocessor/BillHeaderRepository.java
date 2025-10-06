// BillHeaderRepository.java
package com.example.excelbatchprocessor.repository;
import com.example.excelbatchprocessor.model.BillHeader;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BillHeaderRepository extends JpaRepository<BillHeader, Long> {
    Optional<BillHeader> findByInno(String inno);
}
