package org.example.sportsclub.repo;

import org.example.sportsclub.dto.AthleteDetailsDTO;
import org.example.sportsclub.entity.Athlete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AthleteRepository extends JpaRepository<Athlete, Long> {

    @Query(value = """
        SELECT a.full_name AS fullName,
               a.age AS age,
               s.name AS sport,
               c.name AS club
        FROM athlete a
        JOIN sport s ON a.sport_id = s.sport_id
        JOIN sports_club c ON a.club_id = c.club_id
        """, nativeQuery = true)
    List<AthleteDetailsDTO> findAthleteDetails();
}
