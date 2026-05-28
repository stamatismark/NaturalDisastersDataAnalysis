package saveReports;

public class ISaveReportFactory {
	private String outputFilePath;
	
	
	public ISaveReportFactory(String outputFilePath) {
		super();
		this.outputFilePath = outputFilePath;
	}


	public ISaveReport createSaveReport(String type) {
		if(type.equals("text"))
			return new SaveReportTXT(outputFilePath);
		if(type.equals("md"))
			return new SaveReportMD(outputFilePath);
		if(type.equals("html"))
			return new SaveReportHtml(outputFilePath);
		return null;
	}
}
