// src/main/java/com/example/excelbatchprocessor/mapper/BillShippedGoodRowMapper.java

package com.example.excelbatchprocessor.mapper;

import com.example.excelbatchprocessor.model.BillHeader;
import com.example.excelbatchprocessor.model.BillShippedGood;
import com.example.excelbatchprocessor.reader.RowMapper;
import com.example.excelbatchprocessor.service.BillHeaderService;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BillShippedGoodRowMapper implements RowMapper<BillShippedGood> {

    @Autowired
    private BillHeaderService headerService;

    @Override
    public BillShippedGood mapRow(Row row) {
        System.out.println("=== PROCESSING SHIPPED GOOD ROW ===");

        // Column 0: inno (for linking)
        String inno = getCellValue(row, 0).trim().toUpperCase();
        // Column 1: sgid
        String sgid = getCellValue(row, 1);
        // Column 2: sgt
        String sgt = getCellValue(row, 2);

        System.out.println("🚚 Shipped Good → Invoice: '" + inno + "', SGID: " + sgid);

        BillHeader header = headerService.findByInno(inno);
        if (header == null) {
            System.err.println("❌ NO HEADER FOR INVOICE: '" + inno + "'");
            return null;
        }

        BillShippedGood shippedGood = new BillShippedGood();
        shippedGood.setSgid(sgid);
        shippedGood.setSgt(sgt);
        shippedGood.setBillHeader(header); // link to header

        System.out.println("✅ MAPPED → Header ID: " + header.getId() + ", SGID: " + sgid);
        return shippedGood;
    }

    private String getCellValue(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? cell.getStringCellValue() : "";
    }

    // Not needed if no numeric columns
    // private double getNumericCellValue(Row row, int cellIndex) { ... }
}