package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtilitiesClass 
{ 
	public String readFirstnameFromExcel(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException 
	{
	FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\fetchingdatfromexceltoutility.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    String firstname = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
    wb.close();
    return firstname;
    
    }
	

	public String readLastnameFromExcel(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException 
	{
	FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\fetchingdatfromexceltoutility.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    
    String lastname = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
    wb.close();
    return lastname;
    
}

	public String readPostalCode(String sheetname,int rownum,int cellnum) throws EncryptedDocumentException, IOException 
	{
	FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\fetchingdatfromexceltoutility.xlsx");
    Workbook wb = WorkbookFactory.create(fis);
    DataFormatter df=new DataFormatter();
    
    String postalcode = df.formatCellValue(wb.getSheet(sheetname).getRow(rownum).getCell(cellnum));
    wb.close();
    return postalcode;
	}
	
	
	//
	public String readPaymentinfo(String sheetname,int rownum, int cellnum) throws EncryptedDocumentException, IOException 
	{
			FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\overviewpagedata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			 String paymentinfo = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
			 wb.close();
			 return paymentinfo;
	}
	
	public String readShippinginfo(String sheetname,int rownum, int cellnum) throws EncryptedDocumentException, IOException 
	{
			FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\overviewpagedata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			 String shippinginfo = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
			 wb.close();
			 return shippinginfo;
	}
	
	public String readItemPrice(String sheetname,int rownum, int cellnum) throws EncryptedDocumentException, IOException 
	{
			FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\overviewpagedata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			 String itemprice = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
			 wb.close();
			 return itemprice;
	}
	public String readTax(String sheetname,int rownum, int cellnum) throws EncryptedDocumentException, IOException 
	{
			FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\overviewpagedata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			 String tax = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
			 wb.close();
			 return tax;
	}
	public String readTotalprice(String sheetname,int rownum, int cellnum) throws EncryptedDocumentException, IOException 
	{
			FileInputStream fis=new FileInputStream("C:\\Users\\Archana Mohapatra\\OneDrive\\Desktop\\ddt\\overviewpagedata.xlsx");
			 Workbook wb = WorkbookFactory.create(fis);
			 String totalprice = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
			 wb.close();
			 return totalprice;
	}
}

