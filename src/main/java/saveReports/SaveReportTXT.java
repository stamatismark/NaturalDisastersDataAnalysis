package saveReports;

public class SaveReportTXT extends SaveReportAbstract {

	public SaveReportTXT(String outputFilePath) {
		// TODO Auto-generated constructor stub
		super(outputFilePath);
	}

	@Override
	protected void writeHeader() {
		// TODO Auto-generated method stub
	}

	@Override
	protected void writeName(String requestName) {
		// TODO Auto-generated method stub

		printWriter.println(requestName);
		countLines++;
	}

	@Override
	protected void writeFilter(String requestFilter) {
		// TODO Auto-generated method stub
		printWriter.println(requestFilter);
		countLines++;
	}

	@Override
	protected void writeTableHeader() {
		// TODO Auto-generated method stub
		printWriter.println("Year\tValue");
		countLines++;
	}

	@Override
	protected void write(int year, int value) {
		// TODO Auto-generated method stub
		printWriter.println(year + "\t" + value);
		countLines++;
	}

	@Override
	protected void writeTableEnd() {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void writeStatistics(String descriptiveStatsString, String regressionResultString) {
		// TODO Auto-generated method stub
		printWriter.println(descriptiveStatsString);
		countLines++;
		printWriter.println(regressionResultString);
		countLines++;
	}

	@Override
	protected void closeFile() {
		// TODO Auto-generated method stub
		printWriter.close();
	}

}
