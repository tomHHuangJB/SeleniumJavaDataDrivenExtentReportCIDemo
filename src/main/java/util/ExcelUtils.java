package util;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

private static Workbook workbook;
private static Sheet sheet;

public static void loadExcel(String filePath,String sheetName) throws IOException {

    try (FileInputStream file = new FileInputStream(filePath)) {
        workbook = new XSSFWorkbook(file);
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            int sheetCount = workbook.getNumberOfSheets();
            StringBuilder names = new StringBuilder();
            for (int i = 0; i < sheetCount; i++) {
                if (i > 0) {
                    names.append(", ");
                }
                names.append(workbook.getSheetName(i));
            }
            throw new IllegalArgumentException(
                    "Sheet not found: " + sheetName + ". Available sheets: " + names
            );
        }
    }

}
public static String getCellData(int row, int col) {
    if (sheet == null) {
        throw new IllegalStateException("Excel sheet is not loaded. Call loadExcel first.");
    }
    Row sheetRow = sheet.getRow(row);
    if (sheetRow == null) {
        return "";
    }
    Cell cell = sheetRow.getCell(col);
    if (cell == null) {
        return "";
    }
    DataFormatter formatter = new DataFormatter();
    return formatter.formatCellValue(cell);
}

public static int getRowCount() {
    return sheet.getPhysicalNumberOfRows();

}

public static int getLastRowNum() {
    if (sheet == null) {
        throw new IllegalStateException("Excel sheet is not loaded. Call loadExcel first.");
    }
    return sheet.getLastRowNum();
}

public static void closeExcel() throws IOException {
    workbook.close();
}



}
