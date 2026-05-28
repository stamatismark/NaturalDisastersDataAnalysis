package saveReports;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.apache.commons.math3.util.Pair;

import data.SingleMeasureRequest;
import dom2app.ISingleMeasureRequest;

public abstract class SaveReportAbstract implements ISaveReport {
	private String outputFilePath;
	protected PrintWriter printWriter;
	protected int countLines;
	public SaveReportAbstract(String outputFilePath) {
		super();
		this.outputFilePath = outputFilePath;
		this.countLines = 0;
	}

	@Override
	public int saveReport(ISingleMeasureRequest singleMeasureRequest) throws IOException {
		// TODO Auto-generated method stub
		FileOutputStream output = new FileOutputStream(outputFilePath);
		printWriter = new PrintWriter(output);
		
		writeHeader();
		writeName(singleMeasureRequest.getRequestName());
		writeFilter(singleMeasureRequest.getRequestFilter());
		
		writeTableHeader();
		List<Pair<Integer, Integer>> measurements = ((SingleMeasureRequest)singleMeasureRequest).getMeasurements();
		System.out.println("Count= " + countLines);
		for(int i = 0; i < measurements.size(); i++) {
			Pair<Integer, Integer> pair = measurements.get(i);
			int year = pair.getFirst();
			int value = pair.getValue();
			write(year, value);
		}
		System.out.println("Count= " + countLines);

		writeTableEnd();
		writeStatistics(singleMeasureRequest.getDescriptiveStatsString(), singleMeasureRequest.getRegressionResultString());
		closeFile();
		return countLines;
	}

	protected abstract void closeFile();

	protected abstract void writeStatistics(String descriptiveStatsString, String regressionResultString);

	protected abstract void writeTableEnd();

	protected abstract void write(int year, int value);

	protected abstract void writeTableHeader();

	protected abstract void writeFilter(String requestFilter);

	protected abstract void writeName(String requestName);

	protected abstract void writeHeader();

}
