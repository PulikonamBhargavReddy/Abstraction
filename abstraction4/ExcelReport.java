package com.abstraction4;

class ExcelReport extends ReportGenerator {
	Object[][] tabularData;

	public ExcelReport(String reportName, Object[][] tabularData) {
		super(reportName);
		this.tabularData = tabularData;
	}

	@Override
	void generateContent() {
	   System.out.println("Generating Excel content with tabular data.");
		
	}

@Override
void openFile() {
	System.out.println("Opening Excel file.");
}
@Override
void writeContent() {
	System.out.println("Writing content to Excel file.");
}
@Override
void saveFile() {
	System.out.println("Saving Excel file.");
}

}

	
	


