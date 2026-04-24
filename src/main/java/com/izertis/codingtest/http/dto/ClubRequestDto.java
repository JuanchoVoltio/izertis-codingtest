package com.izertis.codingtest.http.dto;

import com.izertis.codingtest.domain.model.IClubDto;
import com.izertis.codingtest.domain.model.IPlayerDto;
import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClubRequestDto {
    private String username;
    private String password;
    private String officialName;
    private String popularName;
    private String federation;
    private Boolean publicDetails;
}
