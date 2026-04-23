package com.izertis.codingtest.domain.service;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.domain.model.IClubDto;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.http.dto.ClubResponseDto;

public interface ClubService extends GenericCrudService<ClubRequestDto, ClubResponseDto> {

    ClubResponseDto create(ClubRequestDto newClub) throws InvalidDataException;

}
