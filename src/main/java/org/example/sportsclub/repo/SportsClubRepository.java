package org.example.sportsclub.repo;

import org.example.sportsclub.entity.SportsClub;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SportsClubRepository extends JpaRepository<SportsClub, Long> {}
