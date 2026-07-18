package com.etrm.emsmasterservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.etrm.emsmasterservice.entity.EmsCounterpartyMst;
import com.etrm.emsmasterservice.entity.EmsCounterpartyMstId;

import java.util.List;

public interface CounterpartyRepository extends JpaRepository<EmsCounterpartyMst, EmsCounterpartyMstId> {

    @Query("SELECT f FROM EmsCounterpartyMst f " +
            "WHERE f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
                "FROM EmsCounterpartyMst f2 " +
                "WHERE f2.id.counterpartyCd = f.id.counterpartyCd) order by f.id.counterpartyCd")
    List<EmsCounterpartyMst> findAllLatestConterparty();

    @Query("SELECT f FROM EmsCounterpartyMst f, EmsEntityReqDtl r " +
            "WHERE f.id.counterpartyCd=r.id.counterpartyCd AND r.entity=:entityType AND r.status='A' " +
            "AND r.id.companyCd=:companyCd " +
            "AND f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
            "FROM EmsCounterpartyMst f2 " +
            "WHERE f2.id.counterpartyCd = f.id.counterpartyCd) order by f.id.counterpartyCd")
    List<EmsCounterpartyMst> getLatestEntityList(@Param("entityType") String entity_type, @Param("companyCd") String companyCd);

    @Query("SELECT f FROM EmsCounterpartyMst f " +
            "WHERE f.id.counterpartyCd=:counterpartyCd AND f.id.effDt = ( SELECT MAX(f2.id.effDt) " +
            "FROM EmsCounterpartyMst f2 " +
            "WHERE f2.id.counterpartyCd = f.id.counterpartyCd)")
    List<EmsCounterpartyMst> findConterpartyDetailByCd(@Param("counterpartyCd") String counterpartyCd);

    @Query("SELECT MAX(e.id.counterpartyCd) FROM EmsCounterpartyMst e")
    Long findMaxCounterpartyCd();

    @Query("SELECT COUNT(f) > 0 FROM EmsCounterpartyMst f " +
            "WHERE UPPER(REPLACE(f.counterpartyNm, ' ', '')) = UPPER(REPLACE(:name, ' ', '')) " +
            "AND (:id IS NULL OR f.id.counterpartyCd <> :id)")
    boolean existsCounterpartyName(String name, String id);

    @Query("SELECT COUNT(f) > 0 FROM EmsCounterpartyMst f " +
            "WHERE UPPER(REPLACE(f.counterpartyAbbr, ' ', '')) = UPPER(REPLACE(:abbr, ' ', '')) " +
            "AND (:id IS NULL OR f.id.counterpartyCd <> :id)")
    boolean existsCounterpartyAbbr(String abbr, String id);
}
