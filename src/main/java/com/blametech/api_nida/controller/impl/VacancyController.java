package com.blametech.api_nida.controller.impl;

import com.blametech.api_nida.controller.IVacancyController;
import com.blametech.api_nida.model.dto.req.VacancyCreateDtoReq;
import com.blametech.api_nida.model.dto.req.VacancyUpdateDtoReq;
import com.blametech.api_nida.model.dto.res.VacancyFindDtoRes;
import com.blametech.api_nida.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/vacancy")
@RequiredArgsConstructor
public class VacancyController implements IVacancyController {

    private final VacancyService vacancyService;

    @Override
    @PostMapping
    public void createVacancy(@RequestBody VacancyCreateDtoReq vacancyCreateDtoReq) {
        vacancyService.create(vacancyCreateDtoReq);
    }

    @Override
    @PutMapping("/{id}")
    public void UpdateVacancy(@PathVariable UUID id, @RequestBody VacancyUpdateDtoReq vacancyUpdateDtoReq) {
        vacancyService.update(id, vacancyUpdateDtoReq);
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<VacancyFindDtoRes> getVacancy(@PathVariable UUID id) {
        return ResponseEntity.ok(vacancyService.getById(id));
    }

    @Override
    @DeleteMapping("/{id}")
    public void deleteVacancy(@PathVariable UUID id) {
        vacancyService.delete(id);
    }
}
