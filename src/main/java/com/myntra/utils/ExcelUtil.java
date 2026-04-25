package com.myntra.utils;

import java.io.FileInputStream;

import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	private static final Logger log = (Logger) LoggerUtil.getLogger(ExcelUtil.class);
	    public static Object[][] getTestData(String filePath, String sheetName) {

	        try {
	            FileInputStream fis = new FileInputStream(filePath);
	            log.info("fis: " + fis.toString());
	            Workbook wb = new XSSFWorkbook(fis);
	            log.info("wb " + wb.toString());
	            Sheet sheet = wb.getSheet(sheetName);
	            log.info("Sheet Name: " + sheet.getSheetName());

	            int rows = sheet.getPhysicalNumberOfRows();
	            int cols = sheet.getRow(0).getPhysicalNumberOfCells();

	            Object[][] data = new Object[rows - 1][cols];

				/*
				 * for (int i = 1; i < rows; i++) { for (int j = 0; j < cols; j++) { data[i -
				 * 1][j] = sheet.getRow(i).getCell(j).toString(); } }
				 */
	            DataFormatter formatter = new DataFormatter();

				/*
				 * for (int i = 1; i < rows; i++) { for (int j = 0; j < cols; j++) { data[i -
				 * 1][j] = formatter.formatCellValue( sheet.getRow(i).getCell(j) ); } }
				 */

	            
	            for (int i = 1; i < rows; i++) {
	                Row row = sheet.getRow(i);
	                if (row == null) continue;

	                for (int j = 0; j < cols; j++) {
	                    Cell cell = row.getCell(j);
	                    data[i - 1][j] = (cell != null) 
	                        ? formatter.formatCellValue(cell) 
	                        : "";
	                }
	            }
	            
	            wb.close();
	            return data;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
	}


