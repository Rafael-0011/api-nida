package com.blametech.api_nida.service;

import com.blametech.api_nida.model.dto.req.VacancyCreateDtoReq;
import com.blametech.api_nida.model.dto.req.VacancyUpdateDtoReq;
import com.blametech.api_nida.model.dto.res.VacancyFindDtoRes;
import com.blametech.api_nida.repository.VacancyRepository;
import com.blametech.api_nida.shared.mapper.VacancyMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VacancyService implements CrudService<VacancyCreateDtoReq, VacancyUpdateDtoReq, VacancyFindDtoRes, UUID> {

    private final VacancyRepository vacancyRepository;

    @Override
    public void create(VacancyCreateDtoReq dto) {
        vacancyRepository.save(VacancyMapper.toVacancyEntity(dto));
    }

    @Override
    @Transactional
    public void update(UUID id, VacancyUpdateDtoReq dto) {
        var vacancy = vacancyRepository.findById(id).orElseThrow(() -> new RuntimeException("Vacancy not found"));
        VacancyMapper.toVacancyEntity(vacancy, dto);
    }

    @Override
    public VacancyFindDtoRes getById(UUID id) {
        return vacancyRepository.findById(id)
                .map(VacancyMapper::toVacancyFind)
                .orElseThrow(() -> new RuntimeException("Vacancy not found"));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!vacancyRepository.existsById(id)) {
            throw new RuntimeException("Vacancy not found");
        }
        vacancyRepository.deleteById(id);
    }

    @Override
    public List<VacancyFindDtoRes> listAll() {
        throw new UnsupportedOperationException("listAll method is not implemented yet");
    }
}
