package com.quiz.app.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.quiz.app.entidades.Competicion;
@Repository
public interface CompeticionRepository extends JpaRepository<Competicion, Long> {}