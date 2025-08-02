package com.govind.springdatajpa.service;

import com.govind.springdatajpa.dto.SchoolDto;
import com.govind.springdatajpa.repository.SchoolRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SchoolService {
    private final SchoolRepository schoolRepository;
    private final SchoolMapper schoolMapper;

    public SchoolService(SchoolRepository schoolRepository, SchoolMapper schoolMapper) {
        this.schoolRepository = schoolRepository;
        this.schoolMapper = schoolMapper;
    }

    public SchoolDto saveSchool(SchoolDto schoolDto) {
        var school = this.schoolMapper.toSchool(schoolDto);
        this.schoolRepository.save(school);
        return schoolDto;
    }

    public List<SchoolDto> findAllSchools() {
        return this.schoolRepository
                .findAll()
                .stream()
                .map(this.schoolMapper::toSchoolDto)
                .collect(Collectors.toList());
    }


}
