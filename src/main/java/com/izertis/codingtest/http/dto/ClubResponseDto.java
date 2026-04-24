package com.izertis.codingtest.http.dto;

import com.izertis.codingtest.domain.model.IPlayerDto;
import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ClubResponseDto {
    private String id;
    private String officialName;
    private String popularName;
    private String federation;
    private List<IPlayerDto> players;
}
