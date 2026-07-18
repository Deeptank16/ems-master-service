package com.etrm.emsmasterservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "FMS_COMPANY_OWNER_MST")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCompanyOwnerMst {

    @EmbeddedId
    private EmsCompanyOwnerMstId id;

    @Column(name = "COMPANY_NM", nullable = false, length = 100)
    private String companyNm;

    @Column(name = "COMPANY_ABBR", nullable = false, length = 20)
    private String companyAbbr;

    @Column(name = "PAN_NO", length = 20)
    private String panNo;

    @Column(name = "PAN_ISSUE_DT")
    private LocalDate panIssueDt;

    @Column(name = "NOTES", length = 150)
    private String notes;

    @Column(name = "STATUS", length = 1)
    private String status;

    @Column(name = "CATEGORY", length = 20)
    private String category;

    @Column(name = "WEB_ADDR", length = 100)
    private String webAddr;

    @Column(name = "ENT_BY")
    private Long entBy;

    @Column(name = "ENT_DT")
    private LocalDateTime entDt;

    @Column(name = "MODIFY_BY")
    private Long modifyBy;

    @Column(name = "MODIFY_DT")
    private LocalDateTime modifyDt;

    @Column(name = "INVOICE_PREFIX", length = 3)
    private String invoicePrefix;

    @Column(name = "COMPANY_LOGO", length = 50)
    private String companyLogo;

    @Column(name = "SAP_CODE", length = 20)
    private String sapCode;

    @Column(name = "NCF_CATEGORY", length = 50)
    private String ncfCategory;
}
