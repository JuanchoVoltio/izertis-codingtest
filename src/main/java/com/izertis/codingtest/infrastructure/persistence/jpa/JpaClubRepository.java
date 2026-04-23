package com.izertis.codingtest.infrastructure.persistence.jpa;

import com.izertis.codingtest.infrastructure.persistence.jpa.entity.ClubEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaClubRepository extends JpaRepository<ClubEntity, String> {
}
