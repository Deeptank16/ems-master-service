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
@Table(name = "FMS_COMPANY_EXCHG_ADDR_MST")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCompanyExchgAddrMst {

    @EmbeddedId
    private EmsCompanyExchgAddrMstId id;

    @Column(name = "ADDR", length = 150)
    private String addr;

    @Column(name = "CITY", length = 40)
    private String city;

    @Column(name = "PIN")
    private Long pin;

    @Column(name = "STATE", length = 40)
    private String state;

    @Column(name = "ZONE", length = 1)
    private String zone;

    @Column(name = "COUNTRY", length = 40)
    private String country;

    @Column(name = "PHONE", length = 20)
    private String phone;

    @Column(name = "MOBILE", length = 20)
    private String mobile;

    @Column(name = "ALT_PHONE", length = 20)
    private String altPhone;

    @Column(name = "FAX_1", length = 20)
    private String fax1;

    @Column(name = "FAX_2", length = 20)
    private String fax2;

    @Column(name = "EMAIL", length = 40)
    private String email;

    @Column(name = "ENT_BY")
    private Long entBy;

    @Column(name = "ENT_DT")
    private LocalDateTime entDt;

    @Column(name = "MODIFY_BY")
    private Long modifyBy;

    @Column(name = "MODIFY_DT")
    private LocalDateTime modifyDt;
}
