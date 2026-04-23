package com.izertis.codingtest.application;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.http.dto.ClubRequestDto;
import com.izertis.codingtest.infrastructure.persistence.jpa.JpaClubRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ClubServiceImplTest {
    @Mock
    JpaClubRepository clubRepository;

    @InjectMocks
    ClubServiceImpl testSubject;

    @Test
    void givenInvalidEmail_whenCreateClub_thenThrowInvalidDataException(){
        //GIVEN
        ClubRequestDto dummyClub = ClubRequestDto.builder()
                .username("bla#mail.com")
                .password("pswd1234")
                .federation("CMBL")
                .build();

        //WHEN - THEN
        InvalidDataException ex = assertThrows(InvalidDataException.class,
                () -> testSubject.create(dummyClub));

        assertEquals("The club data is not correct please verify.", ex.getMessage());
    }
}