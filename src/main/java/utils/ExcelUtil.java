package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
    private static final String EXCEL_FILE_PATH = "src/test/resources/data/RegistrationData.xlsx";
    private static final String SHEET_NAME = "TestData";

    // Read a single data row as Map<headerKey, value>
    public static Map<String, String> getRowAsMap(int rowNumber) throws IOException {
        try (FileInputStream in = new FileInputStream(EXCEL_FILE_PATH);
             Workbook wb = new XSSFWorkbook(in)) {
            
            Sheet sheet = wb.getSheet(SHEET_NAME);
            Row header = sheet.getRow(0);
            Row row = sheet.getRow(rowNumber);

            Map<String, String> map = new LinkedHashMap<>();
            for (int c = 0; c < header.getLastCellNum(); c++) {
                String key = getCellValue(header.getCell(c)).toLowerCase().trim();
                String val = getCellValue(row.getCell(c));
                map.put(key, val);
            }
            return map;
        }
    }

    private static String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:  return cell.getStringCellValue().trim();
            case NUMERIC: return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            default:      return "";
        }
    }
}
