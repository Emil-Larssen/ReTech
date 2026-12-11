package com.emillarssen.retech.repository;


import com.emillarssen.retech.model.RepairCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface RepaircaseRepository extends JpaRepository<RepairCase,Long> {

    Optional<RepairCase> findByCaseId(Long id);
}
