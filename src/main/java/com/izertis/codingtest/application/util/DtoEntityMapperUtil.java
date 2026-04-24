package com.izertis.codingtest.application.util;

import com.izertis.codingtest.domain.model.IClubDto;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.ClubEntity;

public class DtoEntityMapperUtil {

    public static ClubEntity toClubEntity(ClubRequestDto dto){
        ClubEntity entity = new ClubEntity();
        entity.setOfficialName(dto.getOfficialName());
        entity.setPopularName(dto.getPopularName());
        entity.setPublicDetails(dto.getPublicDetails());
        entity.setFederation(dto.getFederation());

        return entity;
    }

    public static ClubResponseDto toClubResponseDto(ClubEntity entity) {
        ClubResponseDto clubResponseDto = new ClubResponseDto();
        clubResponseDto.setId(entity.getId().toString());
        clubResponseDto.setOfficialName(entity.getOfficialName());
        clubResponseDto.setFederation(entity.getFederation());
        return clubResponseDto;
    }

}
