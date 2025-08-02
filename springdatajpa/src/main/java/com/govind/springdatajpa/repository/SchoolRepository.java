package com.govind.springdatajpa.repository;

import com.govind.springdatajpa.model.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School, Integer> {
}
