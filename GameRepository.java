package com.example.TIC_TAC_TOE.repository;

import com.example.TIC_TAC_TOE.models.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
}
