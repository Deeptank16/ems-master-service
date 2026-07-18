package com.etrm.emsmasterservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "FMS_COUNTRY_MST")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCountryMst {

    @Id
    @Column(name = "COUNTRY_CODE", nullable = false, length = 5)
    private String countryCode;

    @Column(name = "COUNTRY_NM", nullable = false, length = 50)
    private String countryNm;

    @Column(name = "ISO_CODE", nullable = false, length = 5)
    private String isoCode;
}
