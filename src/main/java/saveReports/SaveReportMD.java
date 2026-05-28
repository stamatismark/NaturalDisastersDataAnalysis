package saveReports;

public class SaveReportMD extends SaveReportAbstract{

	public SaveReportMD(String outputFilePath) {
		super(outputFilePath);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void writeHeader() {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void writeName(String requestName) {
		// TODO Auto-generated method stub
		printWriter.println("**" +requestName+"**");
		countLines++;
	}

	@Override
	protected void writeFilter(String requestFilter) {
		// TODO Auto-generated method stub
		printWriter.println("_" +requestFilter+"_");
		countLines++;
	}
	@Override
	protected void writeTableHeader() {
		// TODO Auto-generated method stub
		printWriter.println("|*Year*|*Value*|");
		countLines++;
		printWriter.println("|----|----|");
		countLines++;
	}
	@Override
	protected void write(int year, int value) {
		// TODO Auto-generated method stub
		printWriter.println("|" + year + " |" + value + "|");
		countLines++;
	}
	@Override
	protected void writeTableEnd() {
		// TODO Auto-generated method stub
		printWriter.println("");
		countLines++;
	}

	@Override
	protected void writeStatistics(String descriptiveStatsString, String regressionResultString) {
		// TODO Auto-generated method stub
		printWriter.println(descriptiveStatsString +"\n");
		countLines+=2;
		printWriter.println(regressionResultString +"\n");
		countLines+=2;
	}
	@Override
	protected void closeFile() {
		// TODO Auto-generated method stub
		printWriter.close();
	}
}
