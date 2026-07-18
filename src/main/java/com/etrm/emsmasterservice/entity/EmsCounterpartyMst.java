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
@Table(name = "FMS_COUNTERPARTY_MST")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCounterpartyMst {

    @EmbeddedId
    private EmsCounterpartyMstId id;

    @Column(name = "COUNTERPARTY_NM", nullable = false, length = 100)
    private String counterpartyNm;

    @Column(name = "COUNTERPARTY_ABBR", nullable = false, length = 20)
    private String counterpartyAbbr;

    @Column(name = "PAN_NO", length = 20)
    private String panNo;

    @Column(name = "PAN_ISSUE_DT")
    private LocalDate panIssueDt;

    @Column(name = "CATEGORY", length = 20)
    private String category;

    @Column(name = "WEB_ADDR", length = 100)
    private String webAddr;

    @Column(name = "NOTES", length = 150)
    private String notes;

    @Column(name = "STATUS", length = 1)
    private String status;

    @Column(name = "KYC", length = 1)
    private String kyc;

    @Column(name = "IGX", length = 1)
    private String igx;

    @Column(name = "ENT_BY", precision = 6, scale = 0)
    private Long entBy;

    @Column(name = "ENT_DT")
    private LocalDateTime entDt;

    @Column(name = "MODIFY_BY", precision = 6, scale = 0)
    private Long modifyBy;

    @Column(name = "MODIFY_DT")
    private LocalDateTime modifyDt;

    @Column(name = "SAP_CODE", length = 20)
    private String sapCode;

    @Column(name = "NCF_CATEGORY", length = 50)
    private String ncfCategory;

    @Column(name = "ENT_PROFILE", precision = 6, scale = 0)
    private Long entProfile;

    @Column(name = "MOD_PROFILE", precision = 6, scale = 0)
    private Long modProfile;
}
