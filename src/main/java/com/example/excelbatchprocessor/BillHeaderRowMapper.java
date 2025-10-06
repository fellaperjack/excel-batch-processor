// src/main/java/com/example/excelbatchprocessor/mapper/BillHeaderRowMapper.java

package com.example.excelbatchprocessor.mapper;

import com.example.excelbatchprocessor.model.BillHeader;
import com.example.excelbatchprocessor.reader.RowMapper;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class BillHeaderRowMapper implements RowMapper<BillHeader> {

    @Override
    public BillHeader mapRow(Row row) {
        System.out.println("=== PROCESSING BILL HEADER ROW ===");

        BillHeader header = new BillHeader();

        // Map by column index — assuming order matches field declaration
        header.setInno(getCellValue(row, 0).trim().toUpperCase()); // ← COLUMN 0 = inno
        header.setTaxid(getCellValue(row, 1));
        header.setIndatim(getNumericCellAsLong(row, 2));
        header.setIndati2m(getNumericCellAsLong(row, 3));
        header.setInty(getNumericCellAsInt(row, 4));
        header.setIrtaxid(getCellValue(row, 5));
        header.setInp(getNumericCellAsInt(row, 6));
        header.setIns(getNumericCellAsInt(row, 7));
        header.setTins(getCellValue(row, 8));
        header.setTob(getNumericCellAsInt(row, 9));
        header.setBid(getCellValue(row, 10));
        header.setTinb(getCellValue(row, 11));
        header.setSbc(getCellValue(row, 12));
        header.setBpc(getCellValue(row, 13));
        header.setBbc(getCellValue(row, 14));
        header.setFt(getNumericCellAsInt(row, 15));
        header.setBpn(getCellValue(row, 16));
        header.setScln(getCellValue(row, 17));
        header.setScc(getCellValue(row, 18));
        header.setCdcn(getCellValue(row, 19));
        header.setCdcd(getNumericCellAsInt(row, 20));
        header.setCrn(getCellValue(row, 21));
        header.setBillid(getCellValue(row, 22));

        header.setTprdis(getNumericCellAsBigDecimal(row, 23));
        header.setTdis(getNumericCellAsBigDecimal(row, 24));
        header.setTadis(getNumericCellAsBigDecimal(row, 25));
        header.setTvam(getNumericCellAsBigDecimal(row, 26));
        header.setTodam(getNumericCellAsBigDecimal(row, 27));
        header.setTbill(getNumericCellAsBigDecimal(row, 28));
        header.setTonw(getNumericCellAsBigDecimal(row, 29));
        header.setTorv(getNumericCellAsBigDecimal(row, 30));
        header.setTocv(getNumericCellAsBigDecimal(row, 31));
        header.setSetm(getNumericCellAsInt(row, 32));
        header.setCap(getNumericCellAsBigDecimal(row, 33));
        header.setInsp(getNumericCellAsBigDecimal(row, 34));
        header.setTvop(getNumericCellAsBigDecimal(row, 35));
        header.setTax17(getNumericCellAsBigDecimal(row, 36));

        header.setTinc(getCellValue(row, 37));
        header.setLno(getCellValue(row, 38));
        header.setLrno(getCellValue(row, 39));
        header.setOcu(getCellValue(row, 40));
        header.setOci(getCellValue(row, 41));
        header.setDco(getCellValue(row, 42));
        header.setDci(getCellValue(row, 43));
        header.setTid(getCellValue(row, 44));
        header.setTot(getNumericCellAsInt(row, 45));
        header.setTor(getNumericCellAsInt(row, 46));
        header.setRid(getCellValue(row, 47));
        header.setLt(getNumericCellAsInt(row, 48));
        header.setCno(getCellValue(row, 49));
        header.setDid(getCellValue(row, 50));
        header.setAsn(getCellValue(row, 51));
        header.setAsd(getNumericCellAsLong(row, 52));
        header.setClientIdentifier(getCellValue(row, 53));

        System.out.println("📄 HEADER → Invoice: '" + header.getInno() + "', TaxID: " + header.getTaxid());

        return header;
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