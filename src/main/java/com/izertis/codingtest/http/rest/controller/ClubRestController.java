package com.izertis.codingtest.http.rest.controller;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.domain.service.ClubService;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/${app.version}/club")
public class ClubRestController implements CrudRestControler<ClubRequestDto, ClubResponseDto>{

    private final ClubService service;

    @Autowired
    public ClubRestController(ClubService service){
        this.service = service;
    }
    @Override
    @PostMapping
    public ResponseEntity<ClubResponseDto> create(@RequestBody ClubRequestDto dto) throws InvalidDataException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }
}
