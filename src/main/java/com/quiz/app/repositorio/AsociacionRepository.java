package com.quiz.app.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.quiz.app.entidades.Asociacion;

@Repository
public interface AsociacionRepository extends JpaRepository<Asociacion, Long> {}