// src/main/java/com/example/excelbatchprocessor/model/BillPayment.java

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
@Table(name = "bill_payments")
public class BillPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB-generated

    @Column(name = "iinn")
    private String iinn;

    @Column(name = "acn")
    private String acn;

    @Column(name = "trmn")
    private String trmn;

    @Column(name = "pmt")
    private Integer pmt;

    @Column(name = "trn")
    private String trn;

    @Column(name = "pcn")
    private String pcn;

    @Column(name = "pid")
    private String pid;

    @Column(name = "pdt")
    private Long pdt; // timestamp as long

    @Column(name = "pv", precision = 19, scale = 2)
    private BigDecimal pv;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_header_id")
    private BillHeader billHeader; // linked via invoiceNumber in mapper
}