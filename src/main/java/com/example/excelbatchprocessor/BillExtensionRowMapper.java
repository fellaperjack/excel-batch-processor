// src/main/java/com/example/excelbatchprocessor/mapper/BillExtensionRowMapper.java

package com.example.excelbatchprocessor.mapper;

import com.example.excelbatchprocessor.model.BillExtension;
import com.example.excelbatchprocessor.model.BillHeader;
import com.example.excelbatchprocessor.reader.RowMapper;
import com.example.excelbatchprocessor.service.BillHeaderService;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BillExtensionRowMapper implements RowMapper<BillExtension> {

    @Autowired
    private BillHeaderService headerService;

    @Override
    public BillExtension mapRow(Row row) {
        System.out.println("=== PROCESSING BILL EXTENSION ROW ===");

        // ✅ Read invoice number (inno) from column 0
        String inno = getCellValue(row, 0).trim().toUpperCase();

        // ✅ Find linked header
        BillHeader header = headerService.findByInno(inno);
        if (header == null) {
            System.err.println("❌ NO HEADER FOR INNO: '" + inno + "'");
            return null;
        }

        // ✅ DECLARE & ASSIGN variables for key and value
        String extensionKey = getCellValue(row, 1);
        String extensionValue = getCellValue(row, 2);

        System.out.println("📎 Extension → Invoice: '" + inno + "', Key: '" + extensionKey + "'");

        // ✅ Create and populate entity
        BillExtension extension = new BillExtension();
        extension.setKey(extensionKey);
        extension.setValue(extensionValue);
        extension.setBillHeader(header);

        System.out.println("✅ MAPPED EXTENSION → Header ID: " + header.getId() + ", Key: " + extensionKey);
        return extension;
    }

    private String getCellValue(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? cell.getStringCellValue() : "";
    }
}