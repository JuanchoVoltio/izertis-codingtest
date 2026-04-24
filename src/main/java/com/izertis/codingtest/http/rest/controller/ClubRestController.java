package com.izertis.codingtest.http.rest.controller;

import java.util.List;
import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.domain.service.ClubService;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/${app.version}/club")
@CrossOrigin(origins = "*")
public class ClubRestController implements CrudRestControler<ClubRequestDto, ClubResponseDto>{

    private final ClubService service;

    @Autowired
    public ClubRestController(ClubService service){
        this.service = service;
    }
    @Override
    @PostMapping("/public")
    public ResponseEntity<ClubResponseDto> create(@RequestBody ClubRequestDto dto) throws InvalidDataException {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<ClubResponseDto>> getAllPublicClubs(){
        return ResponseEntity.ok(service.getAllPublicClubs());
    }
}
