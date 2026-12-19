package com.wipro.capstone.data;

import org.apache.poi.ss.usermodel.*;
import java.io.InputStream;
import java.io.IOException;

/** Reads named test cases from the workbook on the test classpath. */
public final class LoginData {
    private LoginData() {}

    public static String[] find(String caseId) {
        try (InputStream in = LoginData.class.getResourceAsStream("/testdata/login-cases.xlsx")) {
            if (in == null) throw new IllegalStateException("Login workbook not found");
            try (Workbook workbook = WorkbookFactory.create(in)) {
                Sheet sheet = workbook.getSheet("LoginCases");
                if (sheet == null) throw new IllegalStateException("LoginCases sheet not found");
                DataFormatter formatter = new DataFormatter();
                String[] result = null;
                for (Row row : sheet) {
                    if (row.getRowNum() == 0) continue;
                    if (formatter.formatCellValue(row.getCell(0)).equals(caseId)) {
                        if (result != null) throw new IllegalArgumentException("Duplicate login case: " + caseId);
                        result = new String[] {
                            formatter.formatCellValue(row.getCell(1)),
                            formatter.formatCellValue(row.getCell(2)),
                            formatter.formatCellValue(row.getCell(3))
                        };
                    }
                }
                if (result == null || result[2].isBlank())
                    throw new IllegalArgumentException("Missing or incomplete login case: " + caseId);
                return result;
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read login workbook", e);
        }
    }
}
