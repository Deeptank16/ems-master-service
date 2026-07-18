package com.etrm.emsmasterservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.etrm.emsmasterservice.entity.EmsCounterpartyAddrMst;
import com.etrm.emsmasterservice.entity.EmsCounterpartyAddrMstId;

import java.util.List;

public interface CounterpartyAddRepository extends JpaRepository<EmsCounterpartyAddrMst, EmsCounterpartyAddrMstId> {

    @Query("SELECT f FROM EmsCounterpartyAddrMst f " +
            "WHERE f.id.counterpartyCd=:counterpartyCd AND f.id.addressType=:addressType " +
            "AND f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
            "FROM EmsCounterpartyAddrMst f2 " +
            "WHERE f2.id.counterpartyCd = f.id.counterpartyCd and f2.id.addressType = f.id.addressType)")
    List<EmsCounterpartyAddrMst> findConterpartyAddressDetailByCd(@Param("counterpartyCd") String counterpartyCd, @Param("addressType") String addressType);

    List<EmsCounterpartyAddrMst> findTopByIdCounterpartyCdAndIdAddressTypeOrderByIdEffDtDesc(
            Long counterpartyCd,
            String addressType);
}
