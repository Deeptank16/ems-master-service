package com.etrm.emsmasterservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCompanyOwnerMstDto {

    private String companyCd;
    private String effDt;

    private String companyNm;
    private String companyAbbr;
    private String panNo;
    private String panIssueDt;
    private String notes;
    private String status;
    private String category;
    private String webAddr;
    private Long entBy;
    private String entDt;
    private Long modifyBy;
    private String modifyDt;
    private String invoicePrefix;
    private String companyLogo;
    private String sapCode;
    private String ncfCategory;
}
