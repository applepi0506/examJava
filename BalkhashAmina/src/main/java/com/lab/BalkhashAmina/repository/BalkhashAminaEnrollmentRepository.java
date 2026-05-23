package com.lab.BalkhashAmina.repository;

import com.lab.BalkhashAmina.entity.BalkhashAminaEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BalkhashAminaEnrollmentRepository extends JpaRepository<BalkhashAminaEnrollment, Long> {

    List<BalkhashAminaEnrollment> findByUserId(Long userId);
}
