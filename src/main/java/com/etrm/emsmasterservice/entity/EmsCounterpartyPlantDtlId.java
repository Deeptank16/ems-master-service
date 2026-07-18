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
public class EmsCounterpartyPlantDtlId implements Serializable {

    @Column(name = "COMPANY_CD", nullable = false)
    private Long companyCd;

    @Column(name = "COUNTERPARTY_CD", nullable = false)
    private Long counterpartyCd;

    @Column(name = "ENTITY", nullable = false, length = 1)
    private String entity;

    @Column(name = "SEQ_NO", nullable = false)
    private Integer seqNo;

    @Column(name = "EFF_DT", nullable = false)
    private LocalDate effDt;
}
