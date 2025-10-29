package com.test.firstdemo.repository;

import com.test.firstdemo.entity.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepository extends JpaRepository<Virement,Long> {
}
