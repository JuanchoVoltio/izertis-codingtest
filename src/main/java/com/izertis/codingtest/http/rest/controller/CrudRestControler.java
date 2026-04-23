package com.izertis.codingtest.http.rest.controller;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import org.springframework.http.ResponseEntity;

public interface CrudRestControler<Rq, Rs> {
    ResponseEntity<Rs>create(Rq dto) throws InvalidDataException;
}
