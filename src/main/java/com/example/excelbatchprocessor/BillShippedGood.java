// src/main/java/com/example/excelbatchprocessor/model/BillShippedGood.java

package com.example.excelbatchprocessor.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(exclude = "billHeader")
@Entity
@Table(name = "bill_shipped_goods")
public class BillShippedGood {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // ← DB-generated, not from Excel

    @Column(name = "sgid")
    private String sgid; // ← From Excel column 0

    @Column(name = "sgt")
    private String sgt; // ← From Excel column 1

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_header_id")
    private BillHeader billHeader; // ← Will link via invoiceNumber in mapper
}