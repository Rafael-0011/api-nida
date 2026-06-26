package com.blametech.api_nida.controller;

import com.blametech.api_nida.model.dto.req.VacancyCreateDtoReq;
import com.blametech.api_nida.model.dto.req.VacancyUpdateDtoReq;
import com.blametech.api_nida.model.dto.res.VacancyFindDtoRes;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

public interface IVacancyController {
    void createVacancy(VacancyCreateDtoReq vacancyCreateDtoReq);
    void UpdateVacancy(UUID id, VacancyUpdateDtoReq vacancyUpdateDtoReq);
    ResponseEntity<VacancyFindDtoRes> getVacancy(UUID id);
    void deleteVacancy(UUID id);

}
