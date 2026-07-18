package com.etrm.emsmasterservice.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.etrm.emsmasterservice.dto.CounterpartyRequestDTO;
import com.etrm.emsmasterservice.dto.EmsCounterpartyAddrDTO;
import com.etrm.emsmasterservice.dto.EmsCounterpartyMstDTO;
import com.etrm.emsmasterservice.dto.ProfileDTO;
import com.etrm.emsmasterservice.entity.EmsCountryMst;
import com.etrm.emsmasterservice.service.MasterService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/master")
@RequiredArgsConstructor
public class MasterController {

    private final MasterService masterService;

    @GetMapping("/counterpartyList")
    public ResponseEntity<List<EmsCounterpartyMstDTO>> getCounterpartyList() {
        List<EmsCounterpartyMstDTO> fmsCounterpartyMst = masterService.getCounterparyList();
        return new ResponseEntity<>(fmsCounterpartyMst, HttpStatus.OK);
    }

    @GetMapping("/entityList")
    public ResponseEntity<?> getEntityList(@RequestParam("entityType") String entity_type, HttpServletRequest request) {
        String companyCd = request.getHeader("X-Company-Cd");
        List<?> entitylist = masterService.getEntityList(entity_type, companyCd);
        return new ResponseEntity<>(entitylist, HttpStatus.OK);
    }

    @GetMapping("/countryList")
    public ResponseEntity<List<EmsCountryMst>> getCountryList() {
        List<EmsCountryMst> emsCountryMst = masterService.getCountryList();
        return new ResponseEntity<>(emsCountryMst, HttpStatus.OK);
    }

    @GetMapping("/counterpartyDetails/{counterpartyCd}")
    public Optional<EmsCounterpartyMstDTO> getCounterpartyDetail(@PathVariable("counterpartyCd") String counterpartyCd) {
        return masterService.getCounterpartyDetail(counterpartyCd);
    }

    @GetMapping("/counterpartyAddressDetails/{counterpartyCd}")
    public Optional<EmsCounterpartyAddrDTO> getCounterpartyAddressDetail(@PathVariable("counterpartyCd") String counterpartyCd) {
        return masterService.getCounterpartyAddressDetail(counterpartyCd);
    }

    @PutMapping("/updateCounterparty")
    public ResponseEntity<?> updateCounterparty(@RequestBody CounterpartyRequestDTO request) {
        Map<String, String> res = masterService.saveOrUpdateCounterparty(request, "MODIFY");
        return ResponseEntity.ok(res);
    }

    @PostMapping("/createCounterparty")
    public ResponseEntity<?> createCounterparty(@RequestBody CounterpartyRequestDTO request) {
        Map<String, String> res = masterService.saveOrUpdateCounterparty(request, "INSERT");
        return ResponseEntity.ok(res);
    }

    @GetMapping("/company-list")
    public List<ProfileDTO> getCompanyList() {
        return masterService.getCompanyList();
    }
}
