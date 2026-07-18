package com.etrm.emsmasterservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCounterpartyMstDTO {

    private String counterpartyCd;
    private String effDt;

    private String counterpartyNm;
    private String counterpartyAbbr;
    private String panNo;
    private String panIssueDt;

    private String category;
    private String webAddr;
    private String notes;
    private String status;
    private String kyc;
    private String igx;

    private Long entBy;
    private String entDt;

    private Long modifyBy;
    private String modifyDt;

    private String sapCode;
    private String ncfCategory;

    private Long entProfile;
    private Long modProfile;
}