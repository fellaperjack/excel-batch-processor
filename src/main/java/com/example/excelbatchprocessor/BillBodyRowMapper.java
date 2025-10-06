// src/main/java/com/example/excelbatchprocessor/mapper/BillBodyRowMapper.java

package com.example.excelbatchprocessor.mapper;

import com.example.excelbatchprocessor.model.BillBody;
import com.example.excelbatchprocessor.model.BillHeader;
import com.example.excelbatchprocessor.reader.RowMapper;
import com.example.excelbatchprocessor.service.BillHeaderService;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class BillBodyRowMapper implements RowMapper<BillBody> {

    @Autowired
    private BillHeaderService headerService;

    @Override
    public BillBody mapRow(Row row) {
        System.out.println("=== PROCESSING BILL BODY ROW ===");

        // Column 0: invoiceNumber (for linking)
        String inno = getCellValue(row, 0).trim().toUpperCase();

        // Map all new fields by column index
        BigDecimal odr = getNumericCellAsBigDecimal(row, 1);
        BigDecimal odam = getNumericCellAsBigDecimal(row, 2);
        String olt = getCellValue(row, 3);
        BigDecimal olr = getNumericCellAsBigDecimal(row, 4);
        BigDecimal olam = getNumericCellAsBigDecimal(row, 5);
        BigDecimal consfee = getNumericCellAsBigDecimal(row, 6);
        BigDecimal spro = getNumericCellAsBigDecimal(row, 7);
        BigDecimal bros = getNumericCellAsBigDecimal(row, 8);
        BigDecimal tcpbs = getNumericCellAsBigDecimal(row, 9);
        BigDecimal cop = getNumericCellAsBigDecimal(row, 10);
        BigDecimal vop = getNumericCellAsBigDecimal(row, 11);
        String bsrn = getCellValue(row, 12);
        BigDecimal tsstam = getNumericCellAsBigDecimal(row, 13);
        BigDecimal cui = getNumericCellAsBigDecimal(row, 14);
        BigDecimal cpr = getNumericCellAsBigDecimal(row, 15);
        BigDecimal sovat = getNumericCellAsBigDecimal(row, 16);

        System.out.println("🧾 Line Item → Invoice: '" + inno + "', OLT: " + olt);


        BillHeader header = headerService.findByInno(inno);
        if (header == null) {
            System.err.println("❌ NO HEADER FOR INVOICE: '" + inno + "'");
            return null;
        }

        BillBody body = new BillBody();
        body.setOdr(odr);
        body.setOdam(odam);
        body.setOlt(olt);
        body.setOlr(olr);
        body.setOlam(olam);
        body.setConsfee(consfee);
        body.setSpro(spro);
        body.setBros(bros);
        body.setTcpbs(tcpbs);
        body.setCop(cop);
        body.setVop(vop);
        body.setBsrn(bsrn);
        body.setTsstam(tsstam);
        body.setCui(cui);
        body.setCpr(cpr);
        body.setSovat(sovat);
        body.setBillHeader(header);

        System.out.println("✅ MAPPED LINE ITEM → Header ID: " + header.getId() + ", OLT: " + olt);
        return body;
    }

    private String getCellValue(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? cell.getStringCellValue() : "";
    }

    private BigDecimal getNumericCellAsBigDecimal(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        if (cell == null) return null;
        return BigDecimal.valueOf(cell.getNumericCellValue());
    }
}