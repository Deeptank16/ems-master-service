package com.etrm.emsmasterservice.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.etrm.emsmasterservice.dto.*;
import com.etrm.emsmasterservice.entity.*;
import com.etrm.emsmasterservice.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MasterService {

    private final CounterpartyRepository counterpartyRepository;
    private final CounterpartyAddRepository counterpartyAddRepository;
    private final CompanyOwnerRepository companyOwnerRepository;
    private final CompanyExchgRepository companyExchgRepository;
    private final CountryRepository countryRepository;

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    DateTimeFormatter formatter_1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public List<EmsCounterpartyMstDTO> getCounterparyList() {

        List<EmsCounterpartyMst> counterpartList = counterpartyRepository.findAllLatestConterparty();

        List<EmsCounterpartyMstDTO> dtoList = counterpartList.stream()
                .map(c -> EmsCounterpartyMstDTO.builder()
                        .counterpartyCd(c.getId().getCounterpartyCd().toString()) // adjust if needed
                        .effDt(c.getId().getEffDt() != null ? c.getId().getEffDt().format(formatter) : null)
                        .counterpartyNm(c.getCounterpartyNm())
                        .counterpartyAbbr(c.getCounterpartyAbbr())
                        .panNo(c.getPanNo())
                        .panIssueDt(c.getPanIssueDt() != null ? c.getPanIssueDt().format(formatter) : null)
                        .category(c.getCategory())
                        .webAddr(c.getWebAddr())
                        .notes(c.getNotes())
                        .status(c.getStatus())
                        .kyc(c.getKyc())
                        .igx(c.getIgx())
                        .entBy(c.getEntBy())
                        .entDt(c.getEntDt() != null ? c.getEntDt().format(formatter) : null)
                        .modifyBy(c.getModifyBy())
                        .modifyDt(c.getModifyDt() != null ? c.getModifyDt().format(formatter) : null)
                        .sapCode(c.getSapCode())
                        .ncfCategory(c.getNcfCategory())
                        .entProfile(c.getEntProfile())
                        .modProfile(c.getModProfile())
                        .build())
                .collect(Collectors.toList());
        return dtoList;
    }

    public List<?> getEntityList(String entity_type, String companyCd)
    {
        if(entity_type.equals("O"))
        {
            List<EmsCompanyOwnerMst> companyOwnerList = companyOwnerRepository.getLatesCompanyOwnerList(companyCd);

            List<EmsCompanyOwnerMstDto> dtoList = companyOwnerList.stream()
                    .map(c -> EmsCompanyOwnerMstDto.builder()
                            .companyCd(c.getId().getCompanyCd() != null? c.getId().getCompanyCd().toString(): null)
                            .effDt(c.getId().getEffDt() != null ? c.getId().getEffDt().format(formatter) : null)
                            .companyNm(c.getCompanyNm())
                            .companyAbbr(c.getCompanyAbbr())
                            .panNo(c.getPanNo())
                            .panIssueDt(c.getPanIssueDt() != null ? c.getPanIssueDt().format(formatter) : null)
                            .notes(c.getNotes())
                            .status(c.getStatus())
                            .category(c.getCategory())
                            .webAddr(c.getWebAddr())
                            .entBy(c.getEntBy())
                            .entDt(c.getEntDt() != null ? c.getEntDt().format(formatter) : null)
                            .modifyBy(c.getModifyBy())
                            .modifyDt(c.getModifyDt() != null ? c.getModifyDt().format(formatter) : null)
                            .invoicePrefix(c.getInvoicePrefix())
                            .companyLogo(c.getCompanyLogo())
                            .sapCode(c.getSapCode())
                            .ncfCategory(c.getNcfCategory())
                            .build())
                    .collect(Collectors.toList());

            return dtoList;
        }
        else if(entity_type.equals("G"))
        {
            List<EmsCompanyExchgMst> companyExchgList = companyExchgRepository.getLatesCompanyExchgList();

            List<EmsCompanyExchgMstDto> dtoList = companyExchgList.stream()
                    .map(c -> EmsCompanyExchgMstDto.builder()
                            .counterpartyCd(c.getId().getCounterpartyCd() != null? c.getId().getCounterpartyCd().toString(): null)
                            .effDt(c.getId().getEffDt() != null ? c.getId().getEffDt().format(formatter) : null)
                            .counterpartyNm(c.getCounterpartyNm())
                            .counterpartyAbbr(c.getCounterpartyAbbr())
                            .panNo(c.getPanNo())
                            .panIssueDt(c.getPanIssueDt() != null ? c.getPanIssueDt().format(formatter) : null)
                            .notes(c.getNotes())
                            .status(c.getStatus())
                            .category(c.getCategory())
                            .webAddr(c.getWebAddr())
                            .entBy(c.getEntBy())
                            .entDt(c.getEntDt() != null ? c.getEntDt().format(formatter) : null)
                            .modifyBy(c.getModifyBy())
                            .modifyDt(c.getModifyDt() != null ? c.getModifyDt().format(formatter) : null)
                            .sapCode(c.getSapCode())
                            .ncfCategory(c.getNcfCategory())
                            .build())
                    .collect(Collectors.toList());

            return dtoList;
        }
        else
        {
            List<EmsCounterpartyMst> counterpartList = counterpartyRepository.getLatestEntityList(entity_type,companyCd);

            List<EmsCounterpartyMstDTO> dtoList = counterpartList.stream()
                    .map(c -> EmsCounterpartyMstDTO.builder()
                            .counterpartyCd(c.getId().getCounterpartyCd().toString()) // adjust if needed
                            .effDt(c.getId().getEffDt() != null ? c.getId().getEffDt().format(formatter) : null)
                            .counterpartyNm(c.getCounterpartyNm())
                            .counterpartyAbbr(c.getCounterpartyAbbr())
                            .panNo(c.getPanNo())
                            .panIssueDt(c.getPanIssueDt() != null ? c.getPanIssueDt().format(formatter) : null)
                            .category(c.getCategory())
                            .webAddr(c.getWebAddr())
                            .notes(c.getNotes())
                            .status(c.getStatus())
                            .kyc(c.getKyc())
                            .igx(c.getIgx())
                            .entBy(c.getEntBy())
                            .entDt(c.getEntDt() != null ? c.getEntDt().format(formatter) : null)
                            .modifyBy(c.getModifyBy())
                            .modifyDt(c.getModifyDt() != null ? c.getModifyDt().format(formatter) : null)
                            .sapCode(c.getSapCode())
                            .ncfCategory(c.getNcfCategory())
                            .entProfile(c.getEntProfile())
                            .modProfile(c.getModProfile())
                            .build())
                    .collect(Collectors.toList());
            return dtoList;
        }
    }

    public List<EmsCountryMst> getCountryList() {
        List<EmsCountryMst> countryList = countryRepository.findAllByOrderByCountryNmAsc();

        return countryList;
    }

    public Optional<EmsCounterpartyMstDTO> getCounterpartyDetail(String counterpartyCd) {

        List<EmsCounterpartyMst> counterpartDetail = counterpartyRepository.findConterpartyDetailByCd(counterpartyCd);

        Optional<EmsCounterpartyMstDTO> dtoList = counterpartDetail.stream()
                .map(c -> EmsCounterpartyMstDTO.builder()
                        .counterpartyCd(c.getId().getCounterpartyCd().toString()) // adjust if needed
                        .effDt(c.getId().getEffDt() != null ? c.getId().getEffDt().format(formatter) : null)
                        .counterpartyNm(c.getCounterpartyNm())
                        .counterpartyAbbr(c.getCounterpartyAbbr())
                        .panNo(c.getPanNo())
                        .panIssueDt(c.getPanIssueDt() != null ? c.getPanIssueDt().format(formatter) : null)
                        .category(c.getCategory())
                        .webAddr(c.getWebAddr())
                        .notes(c.getNotes())
                        .status(c.getStatus())
                        .kyc(c.getKyc())
                        .igx(c.getIgx())
                        .entBy(c.getEntBy())
                        .entDt(c.getEntDt() != null ? c.getEntDt().format(formatter) : null)
                        .modifyBy(c.getModifyBy())
                        .modifyDt(c.getModifyDt() != null ? c.getModifyDt().format(formatter) : null)
                        .sapCode(c.getSapCode())
                        .ncfCategory(c.getNcfCategory())
                        .entProfile(c.getEntProfile())
                        .modProfile(c.getModProfile())
                        .build())
                .findFirst();

        return dtoList;
    }

    public Optional<EmsCounterpartyAddrDTO> getCounterpartyAddressDetail(String counterpartyCd){

        List<EmsCounterpartyAddrMst> counterpartAddressDetail = counterpartyAddRepository.findConterpartyAddressDetailByCd(counterpartyCd,"R");

        Optional<EmsCounterpartyAddrDTO> addressList = counterpartAddressDetail.stream()
                .map(c -> EmsCounterpartyAddrDTO.builder()
                        .counterpartyCd(c.getId().getCounterpartyCd().toString())
                        .addressType(c.getId().getAddressType())
                        .effDt(c.getId().getEffDt() != null ? c.getId().getEffDt().format(formatter) : null)
                        .addr(c.getAddr())
                        .city(c.getCity())
                        .pin(c.getPin())
                        .state(c.getState())
                        .zone(c.getZone())
                        .country(c.getCountry())
                        .phone(c.getPhone())
                        .mobile(c.getMobile())
                        .altPhone(c.getAltPhone())
                        .fax1(c.getFax1())
                        .fax2(c.getFax2())
                        .email(c.getEmail())
                        .build())
                .findFirst();

        return  addressList;
    }

    @Transactional
    public Map<String, String> saveOrUpdateCounterparty(CounterpartyRequestDTO request, String mode) {

        EmsCounterpartyMstDTO counterpartyDTO = request.getCounterparty();
        EmsCounterpartyAddrDTO addressDTO = request.getAddress();

        boolean nameExist=counterpartyRepository.existsCounterpartyName(counterpartyDTO.getCounterpartyNm(),counterpartyDTO.getCounterpartyCd());
        boolean abbrExist=counterpartyRepository.existsCounterpartyAbbr(counterpartyDTO.getCounterpartyAbbr(),counterpartyDTO.getCounterpartyCd());

        String msg= "", msg_type="";
        if(!nameExist && !abbrExist)
        {
            Long counterpartyCd;
            if(mode.equals("INSERT"))
            {
                counterpartyCd= (counterpartyRepository.findMaxCounterpartyCd()) + 1;
            }
            else
            {
                counterpartyCd= Long.valueOf(counterpartyDTO.getCounterpartyCd());
            }

            // ---------- COUNTERPARTY ID ----------
            EmsCounterpartyMstId counterpartyId = new EmsCounterpartyMstId(
                    //Long.valueOf(counterpartyDTO.getCounterpartyCd())
                    counterpartyCd,
                    counterpartyDTO.getEffDt() != null? LocalDate.parse(counterpartyDTO.getEffDt(),formatter_1):null
            );

            // ---------- COUNTERPARTY SAVE / UPDATE ----------
            EmsCounterpartyMst counterparty = counterpartyRepository
                    .findById(counterpartyId)
                    .map(existing -> {
                        existing.setCounterpartyNm(counterpartyDTO.getCounterpartyNm());
                        existing.setCounterpartyAbbr(counterpartyDTO.getCounterpartyAbbr());
                        existing.setPanNo(counterpartyDTO.getPanNo());
                        existing.setPanIssueDt(
                                counterpartyDTO.getPanIssueDt() != null
                                        ? LocalDate.parse(counterpartyDTO.getPanIssueDt(), formatter_1)
                                        : null
                        );
                        existing.setSapCode(counterpartyDTO.getSapCode());
                        existing.setKyc(counterpartyDTO.getKyc());
                        existing.setIgx(counterpartyDTO.getIgx());
                        existing.setNotes(counterpartyDTO.getNotes());
                        existing.setCategory(counterpartyDTO.getCategory());
                        existing.setStatus(counterpartyDTO.getStatus());
                        existing.setNcfCategory(counterpartyDTO.getNcfCategory());
                        existing.setWebAddr(counterpartyDTO.getWebAddr());
                        existing.setModifyBy(1L);
                        existing.setModifyDt(LocalDateTime.now());
                        return existing;
                    })
                    .orElse(
                            EmsCounterpartyMst.builder()
                                    .id(counterpartyId)
                                    .counterpartyNm(counterpartyDTO.getCounterpartyNm())
                                    .counterpartyAbbr(counterpartyDTO.getCounterpartyAbbr())
                                    .panNo(counterpartyDTO.getPanNo())
                                    .panIssueDt(counterpartyDTO.getPanIssueDt() != null
                                            ? LocalDate.parse(counterpartyDTO.getPanIssueDt(), formatter_1)
                                            : null)
                                    .sapCode(counterpartyDTO.getSapCode())
                                    .kyc(counterpartyDTO.getKyc())
                                    .igx(counterpartyDTO.getIgx())
                                    .notes(counterpartyDTO.getNotes())
                                    .category(counterpartyDTO.getCategory())
                                    .webAddr(counterpartyDTO.getWebAddr())
                                    .status(counterpartyDTO.getStatus())
                                    .ncfCategory(counterpartyDTO.getNcfCategory())
                                    .entBy(1L)
                                    .entDt(LocalDateTime.now())
                                    .build()
                    );

            counterpartyRepository.save(counterparty);

            //NEED TO UPDATE PAN NO AT PLANT LEVEL

            // ---------- ADDRESS ID ----------
            EmsCounterpartyAddrMstId addressId = new EmsCounterpartyAddrMstId(
                    //Long.valueOf(counterpartyDTO.getCounterpartyCd())
                    counterpartyCd,
                    addressDTO.getAddressType(),
                    addressDTO.getEffDt() != null? LocalDate.parse(addressDTO.getEffDt(),formatter_1):null
            );

            // ---------- ADDRESS SAVE / UPDATE ----------
            EmsCounterpartyAddrMst address = counterpartyAddRepository
                    .findById(addressId)
                    .map(existing -> {
                        existing.setAddr(addressDTO.getAddr());
                        existing.setCity(addressDTO.getCity());
                        existing.setState(addressDTO.getState());
                        existing.setPin(addressDTO.getPin());
                        existing.setZone(addressDTO.getZone());
                        existing.setCountry(addressDTO.getCountry());
                        existing.setPhone(addressDTO.getPhone());
                        existing.setMobile(addressDTO.getMobile());
                        existing.setAltPhone(addressDTO.getAltPhone());
                        existing.setFax1(addressDTO.getFax1());
                        existing.setFax2(addressDTO.getFax2());
                        existing.setEmail(addressDTO.getEmail());
                        existing.setModifyBy(1L);
                        existing.setModifyDt(LocalDateTime.now());
                        return existing;
                    })
                    .orElse(
                            EmsCounterpartyAddrMst.builder()
                                    .id(addressId)
                                    .addr(addressDTO.getAddr())
                                    .city(addressDTO.getCity())
                                    .state(addressDTO.getState())
                                    .pin(addressDTO.getPin())
                                    .zone(addressDTO.getZone())
                                    .country(addressDTO.getCountry())
                                    .phone(addressDTO.getPhone())
                                    .mobile(addressDTO.getMobile())
                                    .altPhone(addressDTO.getAltPhone())
                                    .fax1(addressDTO.getFax1())
                                    .fax2(addressDTO.getFax2())
                                    .email(addressDTO.getEmail())
                                    .entBy(1L)
                                    .entDt(LocalDateTime.now())
                                    .build()
                    );

            counterpartyAddRepository.save(address);

            if(mode.equals("INSERT"))
            {
                msg="New Counterparty "+counterpartyDTO.getCounterpartyNm()+" Detail Submitted Successfully!";
                msg_type="S";
            }
            else
            {
                msg="Counterparty "+counterpartyDTO.getCounterpartyNm()+" Detail Modified Successfully!";
                msg_type="S";
            }

            return Map.of("message",msg, "message_type",msg_type, "counterpartyCd", counterpartyCd.toString());
        }
        else
        {
            if(nameExist && abbrExist)
            {
                msg="Counterparty Name and Abbreviation Already Exist!";
                msg_type="E";
            }
            else if(nameExist)
            {
                msg="Counterparty Name Already Exist!";
                msg_type="E";
            }
            else if(abbrExist)
            {
                msg="Counterparty Abbreviation Already Exist!";
                msg_type="E";
            }
            return Map.of("message",msg, "message_type",msg_type, "counterpartyCd","");
        }
    }

    public List<ProfileDTO> getCompanyList() {

        List<EmsCompanyOwnerMst> companyOwnerList = companyOwnerRepository.getLatesCompanyOwnerList();
        List<ProfileDTO> dtoList = companyOwnerList.stream()
                .map(c -> ProfileDTO.builder()
                        .companyCd(c.getId().getCompanyCd() != null? c.getId().getCompanyCd().toString(): null)
                        .companyNm(c.getCompanyNm())
                        .companyAbbr(c.getCompanyAbbr())
                        .build())
                .collect(Collectors.toList());

        return dtoList;
    }
}
