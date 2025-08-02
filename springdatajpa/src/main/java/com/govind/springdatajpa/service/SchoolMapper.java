package com.govind.springdatajpa.service;

import com.govind.springdatajpa.dto.SchoolDto;
import com.govind.springdatajpa.model.School;
import org.springframework.stereotype.Service;

@Service
public class SchoolMapper {

    public School toSchool(SchoolDto schoolDto) {
        return new School(schoolDto.name());
    }

    public SchoolDto toSchoolDto(School school) {
        return new SchoolDto(school.getName());
    }


}
