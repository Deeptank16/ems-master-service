package com.etrm.emsmasterservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.etrm.emsmasterservice.entity.EmsCompanyOwnerMst;
import com.etrm.emsmasterservice.entity.EmsCompanyOwnerMstId;

import java.util.List;

public interface CompanyOwnerRepository extends JpaRepository<EmsCompanyOwnerMst, EmsCompanyOwnerMstId> {

    @Query("SELECT f FROM EmsCompanyOwnerMst f " +
            "WHERE f.id.companyCd=:companyCd AND f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
            "FROM EmsCompanyOwnerMst f2 " +
            "WHERE f2.id.companyCd = f.id.companyCd) order by f.id.companyCd")
    List<EmsCompanyOwnerMst> getLatesCompanyOwnerList(@Param("companyCd") String companyCd);

    @Query("SELECT f FROM EmsCompanyOwnerMst f " +
            "WHERE f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
            "FROM EmsCompanyOwnerMst f2 " +
            "WHERE f2.id.companyCd = f.id.companyCd) order by f.id.companyCd")
    List<EmsCompanyOwnerMst> getLatesCompanyOwnerList();
}
