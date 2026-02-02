package org.example.sportsclub.repo;

import org.example.sportsclub.entity.Sport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SportRepository extends JpaRepository<Sport, Long> {}
