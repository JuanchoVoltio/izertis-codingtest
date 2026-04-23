package com.izertis.codingtest.http.rest.controller;

import com.izertis.codingtest.application.util.exception.InvalidDataException;
import com.izertis.codingtest.domain.service.ClubService;
import com.izertis.codingtest.http.dto.ClubResponseDto;
import com.izertis.codingtest.http.rest.exception.ErrorCodes;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class ClubRestControllerTestIT {
    @Autowired
    private MockMvc mvc;
    @Autowired
    ObjectMapper objectMapper;

    @Value("${app.version}")
    String appVersion;

    @MockitoBean
    ClubService service;

    @Test
    public void givenInvalidData_whenCreateClub_thenStatus400() throws Exception {
        //GIVEN
        String errorMessage = "Dummy Error Message";
        String email = "bla@mail.com";
        String password = "pswd1234";
        String federation = "CMBL";
        String requestTemplate = "{\"username\":\"%s\"," +
                "   \"password\":\"%s\"," +
                "   \"federation\":\"%s\" }";

        when(service.create(any())).thenThrow(new InvalidDataException("Dummy Error Message"));

        //WHEN-THEN
        mvc.perform(post("/"+ appVersion + "/club")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format(requestTemplate, email, password, federation)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Dummy Error Message"))
                .andExpect(jsonPath("$.status").value(Integer.toString(ErrorCodes.INVALID_DATA)));
    }

    @Test
    public void givenValidData_whenCreateClub_thenStatus201() throws Exception {
        //GIVEN
        String email = "bla@mail.com";
        String password = "pswd1234";
        String federation = "CMBL";
        String requestTemplate = "{\"username\":\"%s\"," +
                "   \"password\":\"%s\"," +
                "   \"federation\":\"%s\" }";
        ClubResponseDto serviceResponse = ClubResponseDto.builder()
                .username(email)
                .federation(federation)
                .build();

        when(service.create(any())).thenReturn(serviceResponse);

        //WHEN-THEN
        mvc.perform(post("/"+ appVersion + "/club")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format(requestTemplate, email, password, federation)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value(email))
                .andExpect(jsonPath("$.status").value(Integer.toString(ErrorCodes.INVALID_DATA)));
    }

//    @Test
//    public void givenInvalidPassword_whenCreateClub_thenStatus400() throws Exception {
//        //GIVEN
//        String errorMessage = "Dummy Error Message";
//        String email = "bla@mail.com";
//        String password = "badpswd";
//        String federation = "CMBL";
//        String requestTemplate = "{\"username\":\"%s\"," +
//                "   \"password\":\"%s\"," +
//                "   \"federation\":\"%s\" }";
//
//        when(service.create(any())).thenThrow(new InvalidDataException(errorMessage));
//
//        //WHEN-THEN
//        mvc.perform(post("/"+ appVersion + "/club")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(String.format(requestTemplate, email, password, federation)))
//                .andExpect(status().isBadRequest())
//                .andExpect(jsonPath("$.message").value(errorMessage))
//                .andExpect(jsonPath("$.status").value(Integer.toString(ErrorCodes.INVALID_DATA)));
//    }
//
//    @Test
//    public void givenInvalidFederation_whenCreateClub_thenStatus400() throws Exception {
//        //GIVEN
//        String errorMessage = "Dummy Error Message";
//        String email = "bla@mail.com";
//        String password = "pswd1234";
//        String federation = "CMBL";
//        String requestTemplate = "{\"username\":\"%s\"," +
//                "   \"password\":\"%s\"," +
//                "   \"federation\":\"%s\" }";
//
//        when(service.create(any())).thenThrow(new InvalidDataException(errorMessage));
//
//        //WHEN-THEN
//        mvc.perform(post("/"+ appVersion + "/club")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(String.format(requestTemplate, email, password, federation)))
//                .andExpect(status().isBadRequest())
//                .andExpect(jsonPath("$.message").value(errorMessage))
//                .andExpect(jsonPath("$.status").value(Integer.toString(ErrorCodes.INVALID_DATA)));
//    }

}