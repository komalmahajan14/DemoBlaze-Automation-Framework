package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class ExcelUtils {

    /* Apache POI utility method
    to fetch externalized test data */
    public static String getCellData(

            String sheetName,

            int rowNumber,

            int cellNumber) {

        String cellValue = "";
        try {
            FileInputStream file =
                    new FileInputStream(
                            "src/test/resources/testdata/TestData.xlsx");
            XSSFWorkbook workbook =
                    new XSSFWorkbook(file);

            XSSFSheet sheet = workbook.getSheet(sheetName);

            Row row = sheet.getRow(rowNumber);

            Cell cell = row.getCell(cellNumber);

            cellValue = cell.getStringCellValue();

            workbook.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return cellValue;
    }
}