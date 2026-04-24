package com.izertis.codingtest.application;

import com.izertis.codingtest.application.util.DataValidator;
import com.izertis.codingtest.application.util.DtoEntityMapperUtil;
import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.domain.service.ClubService;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import com.izertis.codingtest.infrastructure.persistence.jpa.JpaClubRepository;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.ClubEntity;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.User;
import com.izertis.codingtest.infrastructure.persistence.jpa.entity.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.izertis.codingtest.application.util.DtoEntityMapperUtil.*;

@Service
public class ClubServiceImpl implements ClubService {

    @Autowired
    private JpaClubRepository repository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public ClubResponseDto create(ClubRequestDto newClub) throws InvalidDataException {
        validate(newClub);

        User newUser = new User();
        ClubEntity newClubEntity = toClubEntity(newClub);
        newUser.setUsername(newClub.getUsername());
        newUser.setPassword(passwordEncoder.encode(newClub.getPassword()));

        newClubEntity.setUserId(userRepository.save(newUser).getId());

        return toClubResponseDto(repository.save(newClubEntity));
    }

    @Override
    public List<ClubResponseDto> getAllPublicClubs() {
        return repository.findByPublicDetails(Boolean.TRUE).stream()
                .map(DtoEntityMapperUtil::toClubResponseDto)
                .toList();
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
