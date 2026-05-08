package com.abstraction4;

 class PDFReport extends ReportGenerator{
	String blockText;

	public PDFReport(String reportName, String blockText) {
		super(reportName);
		this.blockText = blockText;
	}

	@Override
	void generateContent() {
		System.out.println("Generating PDF content with block text.");
		
		
	}
	@Override
	void openFile() {
		System.out.println("Opening PDF file.");
	}
	@Override
	void writeContent() {
		System.out.println("Writing content to PDF file.");
	}
	@Override
	void saveFile() {
		System.out.println("Saving PDF file.");
	}

}
