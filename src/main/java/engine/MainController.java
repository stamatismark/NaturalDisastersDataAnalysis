package engine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.math3.util.Pair;

import data.SingleMeasureRequest;
import dom2app.IMeasurementVector;
import dom2app.ISingleMeasureRequest;
import generateReports.IGenerateReports;
import generateReports.IGenerateReportsFactory;
import readFromFile.IReadFromFile;
import readFromFile.IReadFromFileFactory;
import saveReports.ISaveReport;
import saveReports.ISaveReportFactory;
import statistics.DescriptiveStats;
import statistics.IStatistics;
import statistics.IStatisticsFactory;
import statistics.Regression;

public class MainController implements IMainController {
	private List<IMeasurementVector> measurementsVector;
	private List<ISingleMeasureRequest> requestsVector;
	
	
	public MainController() {
		requestsVector = new ArrayList<ISingleMeasureRequest>();
	}

	@Override
	public List<IMeasurementVector> load(String fileName, String delimiter) throws FileNotFoundException, IOException {
		// TODO Auto-generated method stub
		IReadFromFileFactory factory = new IReadFromFileFactory(fileName, delimiter);
		IReadFromFile readFromFile = factory.createReadFromFile(delimiter);
		
		measurementsVector = readFromFile.read();
		return measurementsVector;
	}

	@Override
	public ISingleMeasureRequest findSingleCountryIndicator(String requestName, String countryName,
			String indicatorString) throws IllegalArgumentException {
		// TODO Auto-generated method stub
		if(requestName.isEmpty() || countryName.isEmpty() || indicatorString.isEmpty())
			throw new IllegalArgumentException("An argument is empty");
		IGenerateReportsFactory factory = new IGenerateReportsFactory(requestName, countryName, indicatorString, 0, 0);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicator(measurementsVector);

		requestsVector.add(singleMeasureRequest);
		return singleMeasureRequest;
	}

	@Override
	public ISingleMeasureRequest findSingleCountryIndicatorYearRange(String requestName, String countryName,
			String indicatorString, int startYear, int endYear) throws IllegalArgumentException {
		// TODO Auto-generated method stub
		if(requestName.isEmpty() || countryName.isEmpty() || indicatorString.isEmpty())
			throw new IllegalArgumentException("An argument is empty");
		
		IGenerateReportsFactory factory = new IGenerateReportsFactory(requestName, countryName, indicatorString, startYear, endYear);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicatorYearRange(measurementsVector);
		requestsVector.add(singleMeasureRequest);
		return singleMeasureRequest;
	}

	@Override
	public Set<String> getAllRequestNames() {
		// TODO Auto-generated method stub
		Set<String> requestNames = new HashSet<String>();
		for(int i = 0; i < requestsVector.size(); i++) {
			ISingleMeasureRequest singleMeasureRequest = requestsVector.get(i);
			requestNames.add(singleMeasureRequest.getRequestName());
		}
		return requestNames;
	}

	@Override
	public ISingleMeasureRequest getRequestByName(String requestName) {
		// TODO Auto-generated method stub
		for(int i = 0; i < requestsVector.size(); i++) {
			ISingleMeasureRequest singleMeasureRequest = requestsVector.get(i);

			if(singleMeasureRequest.getRequestName().equals(requestName))
				return singleMeasureRequest;
		}
		return null;
	}

	@Override
	public ISingleMeasureRequest getRegression(String requestName) {
		// TODO Auto-generated method stub
		ISingleMeasureRequest singleMeasureRequest = getRequestByName(requestName);
		//update
		if(singleMeasureRequest == null)
			return null;
		if(singleMeasureRequest.getAnswer().getMeasurements().size() == 0)
			return null;
		IStatisticsFactory factory = new IStatisticsFactory();
		IStatistics statistics = factory.createStatistics("default");
		List<Pair<Integer,Integer>> measurements = ((SingleMeasureRequest)singleMeasureRequest).getMeasurements();
		Regression regression = statistics.calculateRegression(measurements);
		
		((SingleMeasureRequest)singleMeasureRequest).setRegression(regression);
		
		return singleMeasureRequest;
	}

	@Override
	public ISingleMeasureRequest getDescriptiveStats(String requestName) {
		// TODO Auto-generated method stub
		ISingleMeasureRequest singleMeasureRequest = getRequestByName(requestName);

		if(singleMeasureRequest == null)
			return null;
		if(singleMeasureRequest.getAnswer().getMeasurements().size() == 0)
			return null;
		IStatisticsFactory factory = new IStatisticsFactory();
		IStatistics statics = factory.createStatistics("default");
		List<Integer> values = ((SingleMeasureRequest)singleMeasureRequest).getValues();
		DescriptiveStats descriptiveStats = statics.calculateDescriptiveStats(values);
		
		((SingleMeasureRequest)singleMeasureRequest).setDescriptiveStats(descriptiveStats);
		return singleMeasureRequest;
	}

	@Override
	public int reportToFile(String outputFilePath, String requestName, String reportType) throws IOException {
		// TODO Auto-generated method stub
	
		ISingleMeasureRequest singleMeasureRequest = getRequestByName(requestName);
		ISaveReportFactory factory = new ISaveReportFactory(outputFilePath);
		ISaveReport saveReport = factory.createSaveReport(reportType);
		if(saveReport == null)
			return -1;
		return saveReport.saveReport(singleMeasureRequest);
	}

}
