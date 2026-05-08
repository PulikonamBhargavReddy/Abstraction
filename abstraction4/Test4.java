package com.abstraction4;

public class Test4 {

	public static void main(String[] args) {
		
		PDFReport pdf= new PDFReport(  "Sample Report",
                "This is sample block text" );
		
		pdf.generateReport();
		System.out.println("----------");
		
		  ExcelReport excel = new ExcelReport(
	                "Sample Report",
	                new Object[][]{
	                        {"Name", "Age"},
	                        {"John", 30},
	                        {"Jane", 25}
	                        
	                }
	        );
		  excel.generateReport();
		  
		  System.out.println("---------");
		  
		  HTMLReport html = new HTMLReport("Sample Report", "<h1>Sample Report</h1> <p>This is a sample report.</p>");
html.generateReport();
	}

}
