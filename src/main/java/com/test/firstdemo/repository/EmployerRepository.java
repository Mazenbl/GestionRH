package com.test.firstdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.test.firstdemo.entity.Employer;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployerRepository extends JpaRepository <Employer,Long> {
    boolean existsByMatricule(String matricule);
}
