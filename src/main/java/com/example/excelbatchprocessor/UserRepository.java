// UserRepository.java
package com.example.excelbatchprocessor.repository;
import com.example.excelbatchprocessor.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
