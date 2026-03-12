package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.print.DocFlavor.STRING;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public abstract class ExcelUtil {

	public static Object[][] getData(String filePath, int sheetIndex) {
		FileInputStream fis = null;
		Object[][] data = null;

		try {
			fis = new FileInputStream(filePath);
		} catch (FileNotFoundException e) {

			e.printStackTrace();
		}

		try {
			XSSFWorkbook book = new XSSFWorkbook(fis);

			XSSFSheet sheet = book.getSheetAt(sheetIndex);
			int rows = sheet.getLastRowNum();
			for (int i = 0; i <= rows; i++) {
				Row row = sheet.getRow(i);
				int cells = row.getLastCellNum();
				data = new Object[rows][sheet.getRow(i).getLastCellNum()];

				for (int j = 0; j <= cells; j++) {
					Cell cell = row.getCell(j);
					switch (cell.getCellType()) {
					case STRING:
						data[i][j] = cell.getStringCellValue();
						break;
					case NUMERIC:
						data[i][j] = cell.getNumericCellValue();
						break;
					default:
						break;
					}

				}
			}

		} catch (IOException e) {

			e.printStackTrace();
		}

		return data;
	}

	public static Object[][] getData(String filePath, String sheetName) {
		FileInputStream fis = null;
		Object[][] data = null;
		try {
			fis = new FileInputStream(filePath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		XSSFWorkbook book = null;
		try {
			book = new XSSFWorkbook(fis);
			XSSFSheet sheet = book.getSheet(sheetName);
			int rows = sheet.getLastRowNum();
			for (int i = 0; i <= rows; i++) {
				Row row = sheet.getRow(i);
				int cells = row.getLastCellNum();

				data = new Object[rows][sheet.getRow(i).getLastCellNum()];

				for (int j = 0; j <= cells; j++) {
					Cell cell = row.getCell(j);
					switch (cell.getCellType()) {
					case STRING:
						data[i][j] = cell.getStringCellValue();
						break;

					case NUMERIC:
						data[i][j] = cell.getNumericCellValue();
					default:
						break;
					}
				}
			}

		} catch (IOException e) {

			e.printStackTrace();
		}

		return data;
	}

	public static Object[][] getDataStartingFromRow(String filePath, String sheetName, int startRow)
			throws FileNotFoundException {

		// FileInputStream fis =null;
		Object[][] data = null;

		FileInputStream fis = new FileInputStream(filePath);

		XSSFWorkbook book = null;
		try {
			book = new XSSFWorkbook(fis);
			XSSFSheet sheet = book.getSheet(sheetName);
			int rows = sheet.getLastRowNum();
			System.err.println("Total number of rows:"+rows);
			int cells = sheet.getRow(0).getLastCellNum();
			System.err.println("Total number of cells:"+cells);
			data = new Object[rows][cells];
			for (int i = startRow; i <= rows; i++) {
				Row row = sheet.getRow(i);

				for (int j = 0; j < cells; j++) {

					Cell cell = row.getCell(j);
					switch (cell.getCellType()) {
					case STRING:
						data[i - startRow][j] = cell.getStringCellValue();
						break;

					case NUMERIC:
						data[i - startRow][j] = cell.getNumericCellValue();
					default:
						break;
					}
				}
			}

		} catch (IOException e) {

			e.printStackTrace();
		}

		return data;

	}
	
	public static List<Object> getRowData(String filePath, String sheetName, int rowNum) throws IOException {

		FileInputStream fis1 = new FileInputStream(filePath);

		XSSFWorkbook book1 = new XSSFWorkbook(fis1);

		XSSFSheet sheet = book1.getSheet(sheetName);
		Row row = sheet.getRow(rowNum);
		List data = new ArrayList();
		for (int i = 0; i < row.getLastCellNum(); i++) {
			Cell cell = row.getCell(i);
			switch (cell.getCellType()) {
			case STRING:
				data.add(cell.getStringCellValue());
				break;
			case NUMERIC:
				data.add(cell.getNumericCellValue());
				break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + cell.getCellType());

			}
		}

		return data;
	}

}
