package saveReports;

public class SaveReportHtml extends SaveReportAbstract {

	public SaveReportHtml(String outputFilePath) {
		super(outputFilePath);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void writeHeader() {
		// TODO Auto-generated method stub
		printWriter.println("<!doctype html>");
		printWriter.println("<html>"); 
		printWriter.println("<head>"); 
		printWriter.println("<meta http-equiv=\"Content-Type\" content\"text/html; charset=windows-1253\">"); 
		printWriter.println("<title>Natural Disaster Data</title>"); 
		printWriter.println("</head>"); 
		printWriter.println("<body>"); 
		printWriter.println();

		countLines+=8;
	}
	@Override
	protected void writeName(String requestName) {
		// TODO Auto-generated method stub
		printWriter.println("<p><b>" +requestName+"</b></p>");
		countLines++;
	}
	@Override
	protected void writeFilter(String requestFilter) {
		// TODO Auto-generated method stub
		printWriter.println("<p><i>" +requestFilter+"</i></p>");
		countLines++;
	}

	@Override
	protected void writeTableHeader() {
		// TODO Auto-generated method stub
		printWriter.println("<table>");
		printWriter.println("<tr>");
		printWriter.println("<td>Year</td>	<td>Value</td>	</tr>\n");
		countLines+=4;
	}
	@Override
	protected void write(int year, int value) {
		// TODO Auto-generated method stub
		printWriter.println("<tr>");
		printWriter.println("<td>" + year + "</td>	<td>" + value + "</td>");
		printWriter.println("</tr>");

		countLines+=3;
	
	}
	@Override
	protected void writeTableEnd() {
		// TODO Auto-generated method stub
		printWriter.println("</table>");
		countLines++;
	}
	
	@Override
	protected void writeStatistics(String descriptiveStatsString, String regressionResultString) {
		// TODO Auto-generated method stub
		printWriter.print("<p>" + descriptiveStatsString);
		printWriter.println("<p>" + regressionResultString +"\n");
		countLines+=3;
	}
	@Override
	protected void closeFile() {
		// TODO Auto-generated method stub
		printWriter.println("</body>");
		printWriter.println("</html>");
		printWriter.close();

		countLines+=2;
	}
}
