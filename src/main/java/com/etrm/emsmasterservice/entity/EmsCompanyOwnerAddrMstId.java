package com.etrm.emsmasterservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class EmsCompanyOwnerAddrMstId implements Serializable {

    @Column(name = "COMPANY_CD", nullable = false)
    private Long companyCd;

    @Column(name = "ADDRESS_TYPE", nullable = false, length = 1)
    private String addressType;

    @Column(name = "EFF_DT", nullable = false)
    private LocalDate effDt;
}
