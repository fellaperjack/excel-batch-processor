// src/main/java/com/example/excelbatchprocessor/model/BillHeader.java

package com.example.excelbatchprocessor.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@ToString(exclude = {"billBodies", "billPayments", "billShippedGoods", "billExtensions"})
@Entity
@Table(name = "bill_headers")
public class BillHeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // === INVOICE IDENTIFIER ===
    @Column(name = "inno", unique = true, nullable = false) // ← PRIMARY LINK KEY FOR CHILD ENTITIES
    private String inno;

    // === OTHER IDENTIFIERS ===
    @Column(name = "taxid")
    private String taxid;

    @Column(name = "indatim")
    private Long indatim; // Unix timestamp

    @Column(name = "indati2m")
    private Long indati2m; // Unix timestamp

    @Column(name = "inty")
    private Integer inty;

    @Column(name = "irtaxid")
    private String irtaxid;

    @Column(name = "inp")
    private Integer inp;

    @Column(name = "ins")
    private Integer ins;

    @Column(name = "tins")
    private String tins;

    @Column(name = "tob")
    private Integer tob;

    @Column(name = "bid")
    private String bid;

    @Column(name = "tinb")
    private String tinb;

    @Column(name = "sbc")
    private String sbc;

    @Column(name = "bpc")
    private String bpc;

    @Column(name = "bbc")
    private String bbc;

    @Column(name = "ft")
    private Integer ft;

    @Column(name = "bpn")
    private String bpn;

    @Column(name = "scln")
    private String scln;

    @Column(name = "scc")
    private String scc;

    @Column(name = "cdcn")
    private String cdcn;

    @Column(name = "cdcd")
    private Integer cdcd;

    @Column(name = "crn")
    private String crn;

    @Column(name = "billid")
    private String billid;

    // === FINANCIALS ===
    @Column(name = "tprdis", precision = 19, scale = 4)
    private BigDecimal tprdis;

    @Column(name = "tdis", precision = 19, scale = 4)
    private BigDecimal tdis;

    @Column(name = "tadis", precision = 19, scale = 4)
    private BigDecimal tadis;

    @Column(name = "tvam", precision = 19, scale = 4)
    private BigDecimal tvam;

    @Column(name = "todam", precision = 19, scale = 4)
    private BigDecimal todam;

    @Column(name = "tbill", precision = 19, scale = 4)
    private BigDecimal tbill;

    @Column(name = "tonw", precision = 19, scale = 4)
    private BigDecimal tonw;

    @Column(name = "torv", precision = 19, scale = 4)
    private BigDecimal torv;

    @Column(name = "tocv", precision = 19, scale = 4)
    private BigDecimal tocv;

    @Column(name = "setm")
    private Integer setm;

    @Column(name = "cap", precision = 19, scale = 4)
    private BigDecimal cap;

    @Column(name = "insp", precision = 19, scale = 4)
    private BigDecimal insp;

    @Column(name = "tvop", precision = 19, scale = 4)
    private BigDecimal tvop;

    @Column(name = "tax17", precision = 19, scale = 4)
    private BigDecimal tax17;

    // === REFERENCES & METADATA ===
    @Column(name = "tinc")
    private String tinc;

    @Column(name = "lno")
    private String lno;

    @Column(name = "lrno")
    private String lrno;

    @Column(name = "ocu")
    private String ocu;

    @Column(name = "oci")
    private String oci;

    @Column(name = "dco")
    private String dco;

    @Column(name = "dci")
    private String dci;

    @Column(name = "tid")
    private String tid;

    @Column(name = "tot")
    private Integer tot;

    @Column(name = "tor")
    private Integer tor;

    @Column(name = "rid")
    private String rid;

    @Column(name = "lt")
    private Integer lt;

    @Column(name = "cno")
    private String cno;

    @Column(name = "did")
    private String did;

    @Column(name = "asn")
    private String asn;

    @Column(name = "asd")
    private Long asd;

    @Column(name = "client_identifier")
    private String clientIdentifier;

    @Column(name = "bodies")
    private String bodies;

    @Column(name = "payments")
    private String payments;

    @Column(name = "shippedgoods")
    private String shippedGoods;

    @Column(name = "extensions")
    private String extensions;

    // === RELATIONSHIPS ===

    @OneToMany(mappedBy = "billHeader", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillBody> billBodies = new ArrayList<>();

    @OneToMany(mappedBy = "billHeader", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillPayment> billPayments = new ArrayList<>();

    @OneToMany(mappedBy = "billHeader", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillShippedGood> billShippedGoods = new ArrayList<>();

    @OneToMany(mappedBy = "billHeader", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BillExtension> billExtensions = new ArrayList<>();

    // ===== BILL BODY =====
    public void addBillBody(BillBody body) {
        billBodies.add(body);
        body.setBillHeader(this);
    }

    public void removeBillBody(BillBody body) {
        billBodies.remove(body);
        body.setBillHeader(null);
    }

    // ===== BILL PAYMENT =====
    public void addBillPayment(BillPayment payment) {
        billPayments.add(payment);
        payment.setBillHeader(this);
    }

    public void removeBillPayment(BillPayment payment) {
        billPayments.remove(payment);
        payment.setBillHeader(null);
    }

    // ===== SHIPPED GOOD =====
    public void addBillShippedGood(BillShippedGood shippedGood) {
        billShippedGoods.add(shippedGood);
        shippedGood.setBillHeader(this);
    }

    public void removeBillShippedGood(BillShippedGood shippedGood) {
        billShippedGoods.remove(shippedGood);
        shippedGood.setBillHeader(null);
    }

    // ===== EXTENSION =====
    public void addBillExtension(BillExtension extension) {
        billExtensions.add(extension);
        extension.setBillHeader(this);
    }

    public void removeBillExtension(BillExtension extension) {
        billExtensions.remove(extension);
        extension.setBillHeader(null);
    }
}