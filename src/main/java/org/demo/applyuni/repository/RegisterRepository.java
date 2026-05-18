package org.demo.applyuni.repository;

import org.demo.applyuni.entity.RegisterAnkette;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegisterRepository extends JpaRepository<RegisterAnkette, Long> {
    boolean existsByEmail(String email);
    RegisterAnkette findByEmail(String email);
}
