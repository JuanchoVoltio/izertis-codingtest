package com.izertis.codingtest.domain.service;

import com.izertis.codingtest.application.util.exception.InvalidDataException;

public interface GenericCrudService <DRq, DRs> {
    DRs create(DRq newRecord) throws InvalidDataException;
}
