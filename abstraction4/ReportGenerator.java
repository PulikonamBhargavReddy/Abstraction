package com.abstraction4;

abstract class ReportGenerator {
	String reportName;

	public ReportGenerator(String reportName) {
		super();
		this.reportName = reportName;
	}
	abstract void generateContent();
	void openFile() {
		
	}
	void writeContent(){
		
	}
	void saveFile(){
		
	}
	void generateReport() {
		openFile();
		generateContent();
        writeContent();
        saveFile();
	}
	

}
