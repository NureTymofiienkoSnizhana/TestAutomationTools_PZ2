package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelColorizer {

    public static void main(String[] args) throws Exception {

        System.out.println("========== Завдання 1 (Excel) ==========");

        FileInputStream fis = new FileInputStream("test.xlsx");
        Workbook wb = new XSSFWorkbook(fis);
        Sheet sheet = wb.getSheetAt(0);

        CellStyle green = wb.createCellStyle();
        green.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        green.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        CellStyle blue = wb.createCellStyle();
        blue.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        blue.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        CellStyle yellow = wb.createCellStyle();
        yellow.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
        yellow.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        for (Row row : sheet) {
            for (Cell cell : row) {

                String value = cell.toString();

                boolean hasDigit = value.matches(".*\\d.*");
                boolean hasLetter = value.matches(".*[a-zA-Zа-яА-Я].*");

                if (hasDigit && !hasLetter) {
                    cell.setCellStyle(green);
                } else if (hasLetter && !hasDigit) {
                    cell.setCellStyle(blue);
                } else if (hasDigit && hasLetter) {
                    cell.setCellStyle(yellow);
                }
            }
        }

        FileOutputStream fos = new FileOutputStream("result.xlsx");
        wb.write(fos);
        wb.close();

        System.out.println("Готово → result.xlsx");
    }
}