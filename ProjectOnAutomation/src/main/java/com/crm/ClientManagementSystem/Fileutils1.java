package com.crm.ClientManagementSystem;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Fileutils1 {

	public String readCommonData(String key) throws IOException {
		FileInputStream f=new FileInputStream(IpathConstants.propertypath);
		Properties p=new Properties();
		p.load(f);
		String data = p.getProperty(key);
		return data;
	}
	
	public String readExcelData(String Sheet, int row, int cell) throws IOException { // it is for string value
		FileInputStream f=new FileInputStream(IpathConstants.excelpath);
        Workbook wb = WorkbookFactory.create(f);
		String data = wb.getSheet(Sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}
	
	public double readExcelDataForNumeric(String Sheet, int row, int cell) throws IOException { // it is for numeric 
		FileInputStream f=new FileInputStream(IpathConstants.excelpath);
        Workbook wb = WorkbookFactory.create(f);
		double data = wb.getSheet(Sheet).getRow(row).getCell(cell).getNumericCellValue();
		return data;
	}
	
	
}
