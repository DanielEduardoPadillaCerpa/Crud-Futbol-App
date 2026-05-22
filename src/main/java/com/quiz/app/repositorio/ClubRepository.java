package com.quiz.app.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quiz.app.entidades.Club;

public interface ClubRepository extends JpaRepository<Club, Long> {
}