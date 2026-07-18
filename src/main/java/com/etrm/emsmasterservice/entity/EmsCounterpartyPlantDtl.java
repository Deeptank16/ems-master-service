package com.etrm.emsmasterservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "FMS_COUNTERPARTY_PLANT_DTL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCounterpartyPlantDtl {

    @EmbeddedId
    private EmsCounterpartyPlantDtlId id;

    @Column(name = "PLANT_NAME", length = 50)
    private String plantName;

    @Column(name = "PLANT_ABBR", length = 20)
    private String plantAbbr;

    @Column(name = "PLANT_ADDR", length = 200)
    private String plantAddr;

    @Column(name = "PLANT_STATE", length = 40)
    private String plantState;

    @Column(name = "PLANT_ZONE", length = 1)
    private String plantZone;

    @Column(name = "PLANT_CITY", length = 40)
    private String plantCity;

    @Column(name = "PLANT_PIN", length = 8)
    private String plantPin;

    @Column(name = "PLANT_SECTOR", length = 4)
    private String plantSector;

    @Column(name = "STATUS", length = 1)
    private String status;

    @Column(name = "ENT_DT")
    private LocalDateTime entDt;

    @Column(name = "ENT_BY")
    private Long entBy;

    @Column(name = "MODIFY_DT")
    private LocalDateTime modifyDt;

    @Column(name = "MODIFY_BY")
    private Long modifyBy;
}
