// src/main/java/com/example/excelbatchprocessor/model/BillExtension.java

package com.example.excelbatchprocessor.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(exclude = "billHeader")
@Entity
@Table(name = "bill_extensions")
public class BillExtension {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB-generated

    @Column(name = "extension_key")
    private String key;   // e.g., "VAT Rate"

    @Column(name = "extension_value", nullable = false)
    private String value; // e.g., "20%"

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bill_header_id", nullable = false)
    private BillHeader billHeader; // linked to invoice
}