package org.example.sportsclub.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "athlete")
public class Athlete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "athlete_id")
    private Long athleteId;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "age")
    private Integer age;

    public Athlete() {}

    public Long getAthleteId() { return athleteId; }
    public String getFullName() { return fullName; }
    public Integer getAge() { return age; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setAge(Integer age) { this.age = age; }
}
