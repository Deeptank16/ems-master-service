package com.etrm.emsmasterservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.etrm.emsmasterservice.entity.EmsCountryMst;

import java.util.List;

public interface CountryRepository extends JpaRepository<EmsCountryMst, String> {
    List<EmsCountryMst> findAllByOrderByCountryNmAsc();
}
