package com.izertis.codingtest.infrastructure.persistence.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Player {
    @Id
    Integer id;
    @Column(unique = true)
    String email;
    String givenName;
    String familyName;
    String nationality;
    LocalDate dateOfBirth;
    @Column(name = "team_id", insertable = false, updatable = false)
    Integer teamId;
}
