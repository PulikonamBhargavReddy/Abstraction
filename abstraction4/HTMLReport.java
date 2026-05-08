package com.abstraction4;

 class HTMLReport extends ReportGenerator{
	 String Markupcontent;

	 public HTMLReport(String reportName, String markupcontent) {
		super(reportName);
		Markupcontent = markupcontent;
	 }

	 @Override
	 void generateContent() {
		System.out.println("Generating HTML content with markup.");
		
		
	 }

@Override
void openFile() {
	System.out.println("Opening HTML file.");
}
@Override
void writeContent() {
	System.out.println("Writing content to HTML file.");
}
@Override
void saveFile() {
	System.out.println("Saving HTML file.");
}
	 

}
