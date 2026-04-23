package com.izertis.codingtest.infrastructure.persistence.jpa.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class ClubEntity {
    @Id
    Integer id;
    @Column(unique = true)
    String username;
    String password;
    String officialName;
    String popularName;
    String Federation;
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "team_id")
    List<Player> players;
}
