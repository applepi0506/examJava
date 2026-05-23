package com.lab.BalkhashAmina.repository;

import com.lab.BalkhashAmina.entity.BalkhashAminaCourse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BalkhashAminaCourseRepository extends JpaRepository<BalkhashAminaCourse, Long> {

    Page<BalkhashAminaCourse> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<BalkhashAminaCourse> findByDepartmentId(Long departmentId, Pageable pageable);
}
