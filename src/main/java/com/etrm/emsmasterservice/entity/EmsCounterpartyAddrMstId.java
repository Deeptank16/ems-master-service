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
public class EmsCounterpartyAddrMstId implements Serializable {

    @Column(name = "COUNTERPARTY_CD", nullable = false, length = 6)
    private Long counterpartyCd;

    @Column(name = "ADDRESS_TYPE", nullable = false, length = 1)
    private String addressType;

    @Column(name = "EFF_DT", nullable = false)
    private LocalDate effDt;
}
