package com.etrm.emsmasterservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsEntityReqDtlId implements Serializable {

    @Column(name = "COMPANY_CD", nullable = false)
    private Integer companyCd;

    @Column(name = "COUNTERPARTY_CD", nullable = false)
    private Integer counterpartyCd;

    @Column(name = "SEQ_NO", nullable = false)
    private Integer seqNo;
}
