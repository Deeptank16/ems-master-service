package com.etrm.emsmasterservice.dto;

import lombok.Data;

@Data
public class CounterpartyRequestDTO {

    private EmsCounterpartyMstDTO counterparty;
    private EmsCounterpartyAddrDTO address;

}