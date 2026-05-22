package com.quiz.app.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.quiz.app.entidades.Jugador;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Long> {}