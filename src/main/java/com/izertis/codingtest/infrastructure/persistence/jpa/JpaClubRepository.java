package com.izertis.codingtest.infrastructure.persistence.jpa;

import com.izertis.codingtest.http.dto.ClubResponseDto;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.ClubEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface JpaClubRepository extends JpaRepository<ClubEntity, String> {
    List<ClubEntity> findByPublicDetails(Boolean isPublic);
}

