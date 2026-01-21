package com.example.Bus.Repository;

import com.example.Bus.Entity.BusPass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface BusPassRepo extends JpaRepository<BusPass, Long> {

    boolean existsByUserIdAndStatus(Long userId, String status);

    List<BusPass> findByStatus(String status);
}
