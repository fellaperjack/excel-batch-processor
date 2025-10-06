// src/main/java/com/example/excelbatchprocessor/model/BillBody.java

package com.example.excelbatchprocessor.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString(exclude = "billHeader")
@Entity
@Table(name = "bill_bodies")
public class BillBody {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB-generated

    @Column(name = "odr", precision = 19, scale = 4)
    private BigDecimal odr;

    @Column(name = "odam", precision = 19, scale = 4)
    private BigDecimal odam;

    @Column(name = "olt")
    private String olt;

    @Column(name = "olr", precision = 19, scale = 4)
    private BigDecimal olr;

    @Column(name = "olam", precision = 19, scale = 4)
    private BigDecimal olam;

    @Column(name = "consfee", precision = 19, scale = 4)
    private BigDecimal consfee;

    @Column(name = "spro", precision = 19, scale = 4)
    private BigDecimal spro;

    @Column(name = "bros", precision = 19, scale = 4)
    private BigDecimal bros;

    @Column(name = "tcpbs", precision = 19, scale = 4)
    private BigDecimal tcpbs;

    @Column(name = "cop", precision = 19, scale = 4)
    private BigDecimal cop;

    @Column(name = "vop", precision = 19, scale = 4)
    private BigDecimal vop;

    @Column(name = "bsrn")
    private String bsrn;

    @Column(name = "tsstam", precision = 19, scale = 4)
    private BigDecimal tsstam;

    @Column(name = "cui", precision = 19, scale = 4)
    private BigDecimal cui;

    @Column(name = "cpr", precision = 19, scale = 4)
    private BigDecimal cpr;

    @Column(name = "sovat", precision = 19, scale = 4)
    private BigDecimal sovat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_header_id")
    private BillHeader billHeader; // linked via invoiceNumber in mapper
}