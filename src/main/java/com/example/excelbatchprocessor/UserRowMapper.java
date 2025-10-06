package com.example.excelbatchprocessor.mapper;

import com.example.excelbatchprocessor.model.User;
import com.example.excelbatchprocessor.reader.RowMapper;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Component;

@Component
public class UserRowMapper implements RowMapper<User> {
    @Override
    public User mapRow(Row row) {
        User user = new User();
        user.setName(getCellValue(row, 0));
        user.setEmail(getCellValue(row, 1));
        return user;
    }

    private String getCellValue(Row row, int cellIndex) {
        var cell = row.getCell(cellIndex);
        return cell != null ? cell.getStringCellValue() : "";
    }
}