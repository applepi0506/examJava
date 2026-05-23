package com.lab.BalkhashAmina.repository;

import com.lab.BalkhashAmina.entity.BalkhashAminaGrade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BalkhashAminaGradeRepository extends JpaRepository<BalkhashAminaGrade, Long> {

    List<BalkhashAminaGrade> findByCourseId(Long courseId);

    List<BalkhashAminaGrade> findByUserId(Long userId);
}
