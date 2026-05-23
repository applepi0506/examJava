package com.lab.BalkhashAmina.repository;

import com.lab.BalkhashAmina.entity.BalkhashAminaDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BalkhashAminaDepartmentRepository extends JpaRepository<BalkhashAminaDepartment, Long> {
}
