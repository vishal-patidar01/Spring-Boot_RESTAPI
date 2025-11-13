package com.vishal.learning.week1.introductionToSpringBoot.repositories;

import com.vishal.learning.week1.introductionToSpringBoot.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
