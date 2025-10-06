package com.example.excelbatchprocessor.reader;

import com.monitorjbl.xlsx.StreamingReader;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.batch.item.ItemReader;
import org.springframework.core.io.Resource;

import java.io.InputStream;
import java.util.Iterator;

public class ExcelItemReader<T> implements ItemReader<T> {

    private final RowMapper<T> rowMapper;
    private final String sheetName;
    private Iterator<Row> rowIterator;
    private boolean headersRead = false;

    public ExcelItemReader(Resource resource, String sheetName, RowMapper<T> rowMapper) {
        this.sheetName = sheetName;
        this.rowMapper = rowMapper;
        try (InputStream inputStream = resource.getInputStream()) {
            Workbook workbook = StreamingReader.builder()
                    .rowCacheSize(100)
                    .bufferSize(4096)
                    .open(inputStream);

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }
            this.rowIterator = sheet.iterator();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read sheet: " + sheetName, e);
        }
    }

    @Override
    public T read() {
        if (!rowIterator.hasNext()) {
            return null;
        }

        Row row = rowIterator.next();

        if (!headersRead) {
            headersRead = true;
            return read(); // skip header
        }

        return rowMapper.mapRow(row);
    }
}