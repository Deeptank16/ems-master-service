package com.etrm.emsmasterservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "FMS_ENTITY_REQ_DTL")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmsEntityReqDtl implements Serializable {

    @EmbeddedId
    private EmsEntityReqDtlId id;

    @Column(name = "ENTITY", nullable = false, length = 1)
    private String entity;

    @Column(name = "REMARK", length = 150)
    private String remark;

    @Column(name = "APRV_NOTE", length = 150)
    private String aprvNote;

    @Column(name = "STATUS", length = 1)
    private String status;

    @Column(name = "REQ_BY")
    private Integer reqBy;

    @Column(name = "REQ_DT")
    private LocalDateTime reqDt;

    @Column(name = "APRV_BY")
    private Integer aprvBy;

    @Column(name = "APRV_DT")
    private LocalDateTime aprvDt;
}
