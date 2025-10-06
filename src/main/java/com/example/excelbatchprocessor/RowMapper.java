package com.example.excelbatchprocessor.reader;

import org.apache.poi.ss.usermodel.Row;

@FunctionalInterface
public interface RowMapper<T> {
    T mapRow(Row row);
}