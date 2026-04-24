package com.izertis.codingtest.domain.service;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface GenericCrudService <DRq, DRs> {
    DRs create(DRq newRecord) throws InvalidDataException;
}
