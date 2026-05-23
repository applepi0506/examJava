package com.lab.BalkhashAmina.repository;

import com.lab.BalkhashAmina.entity.BalkhashAminaUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BalkhashAminaUserRepository extends JpaRepository<BalkhashAminaUser, Long> {

    Optional<BalkhashAminaUser> findByUsername(String username);

    Optional<BalkhashAminaUser> findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
