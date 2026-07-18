package com.etrm.emsmasterservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsCounterpartyAddrDTO {

    private String counterpartyCd;
    private String effDt;
    private String addressType;
    private String addr;
    private String city;
    private Long pin;
    private String state;
    private String zone;
    private String country;

    private String phone;
    private String mobile;
    private String altPhone;

    private String fax1;
    private String fax2;

    private String email;
}