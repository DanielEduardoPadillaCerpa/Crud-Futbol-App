package com.quiz.app.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.quiz.app.entidades.Entrenador;
@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {}