package com.etrm.emsmasterservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.etrm.emsmasterservice.entity.EmsCompanyExchgMst;
import com.etrm.emsmasterservice.entity.EmsCompanyExchgMstId;

import java.util.List;

public interface CompanyExchgRepository extends JpaRepository<EmsCompanyExchgMst,EmsCompanyExchgMstId> {

    @Query("SELECT f FROM EmsCompanyExchgMst f " +
            "WHERE f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
            "FROM EmsCompanyExchgMst f2 " +
            "WHERE f2.id.counterpartyCd = f.id.counterpartyCd) order by f.id.counterpartyCd")
    List<EmsCompanyExchgMst> getLatesCompanyExchgList();

}
