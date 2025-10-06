// src/main/java/com/example/excelbatchprocessor/mapper/BillPaymentRowMapper.java

package com.example.excelbatchprocessor.mapper;

import com.example.excelbatchprocessor.model.BillHeader;
import com.example.excelbatchprocessor.model.BillPayment;
import com.example.excelbatchprocessor.reader.RowMapper;
import com.example.excelbatchprocessor.service.BillHeaderService;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class BillPaymentRowMapper implements RowMapper<BillPayment> {

    @Autowired
    private BillHeaderService headerService;

    @Override
    public BillPayment mapRow(Row row) {
        System.out.println("=== PROCESSING BILL PAYMENT ROW ===");

        // Column 0: inno (for linking)
        String inno = getCellValue(row, 0).trim().toUpperCase();
        // Column 1: iinn
        String iinn = getCellValue(row, 1);
        // Column 2: acn
        String acn = getCellValue(row, 2);
        // Column 3: trmn
        String trmn = getCellValue(row, 3);
        // Column 4: pmt (Integer)
        Integer pmt = getNumericCellAsInt(row, 4);
        // Column 5: trn
        String trn = getCellValue(row, 5);
        // Column 6: pcn
        String pcn = getCellValue(row, 6);
        // Column 7: pid
        String pid = getCellValue(row, 7);
        // Column 8: pdt (Long)
        Long pdt = getNumericCellAsLong(row, 8);
        // Column 9: pv (BigDecimal)
        BigDecimal pv = getNumericCellAsBigDecimal(row, 9);

        System.out.println("💰 Payment → Invoice: '" + inno + "', IINN: " + iinn);

        BillHeader header = headerService.findByInno(inno);
        if (header == null) {
            System.err.println("❌ NO HEADER FOR INVOICE: '" + inno + "'");
            return null;
        }

        BillPayment payment = new BillPayment();
        payment.setIinn(iinn);
        payment.setAcn(acn);
        payment.setTrmn(trmn);
        payment.setPmt(pmt);
        payment.setTrn(trn);
        payment.setPcn(pcn);
        payment.setPid(pid);
        payment.setPdt(pdt);
        payment.setPv(pv);
        payment.setBillHeader(header);

        System.out.println("✅ MAPPED PAYMENT → Header ID: " + header.getId() + ", IINN: " + iinn);
        return payment;
    }

    private String getCellValue(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? cell.getStringCellValue() : "";
    }

    private Integer getNumericCellAsInt(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? (int) cell.getNumericCellValue() : null;
    }

    private Long getNumericCellAsLong(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? (long) cell.getNumericCellValue() : null;
    }

    private BigDecimal getNumericCellAsBigDecimal(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? BigDecimal.valueOf(cell.getNumericCellValue()) : null;
    }
}