package com.izertis.codingtest.application;

import com.izertis.codingtest.application.util.DataValidator;
import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.domain.model.IClubDto;
import com.izertis.codingtest.domain.service.ClubService;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import com.izertis.codingtest.infrastructure.persistence.jpa.JpaClubRepository;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.ClubEntity;
import org.springframework.stereotype.Service;

import static com.izertis.codingtest.application.util.DtoEntityMapperUtil.*;

@Service
public class ClubServiceImpl implements ClubService {

    private JpaClubRepository repository;

    @Override
    public ClubResponseDto create(ClubRequestDto newClub) throws InvalidDataException {
        validate(newClub);

        ClubEntity newClubEntity = toClubEntity(newClub);

        return toClubResponseDto(repository.save(newClubEntity));
    }

    private void validate(ClubRequestDto newClub) throws InvalidDataException {
        if(
                !DataValidator.isAValidEmail(newClub.getUsername())
                || !DataValidator.isAValidPassword(newClub.getPassword())
                || !DataValidator.isAValidFederationName(newClub.getFederation())
        ){
            throw new InvalidDataException("The club data is not correct please verify.");
        }
    }
}
