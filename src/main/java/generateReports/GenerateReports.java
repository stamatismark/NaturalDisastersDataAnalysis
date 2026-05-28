package generateReports;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.math3.util.Pair;

import data.MeasurementVector;
import dom2app.IMeasurementVector;
import dom2app.ISingleMeasureRequest;
import dom2app.ISingleMeasureRequestFactory;

public class GenerateReports implements IGenerateReports {

	private String requestName;
	private String countryName;
	private String indicatorString;
	private int startYear;
	private int endYear;
	
	
	public GenerateReports(String requestName, String countryName, String indicatorString, int startYear, int endYear) {
		super();
		this.requestName = requestName;
		this.countryName = countryName;
		this.indicatorString = indicatorString;
		this.startYear = startYear;
		this.endYear = endYear;
	}


	@Override
	public ISingleMeasureRequest findSingleCountryIndicator(List<IMeasurementVector> measurementsVectors) {
		// TODO Auto-generated method stub
		IMeasurementVector measurementVector = null;
		for(int i = 0; i < measurementsVectors.size(); i++) {
			IMeasurementVector temp = measurementsVectors.get(i);
			if(temp.getCountryName().equals(countryName) && temp.getIndicatorString().equals(indicatorString)) {
				measurementVector = temp;
				break;
			}
		}
		if(measurementVector == null)
			measurementVector = new MeasurementVector(countryName, indicatorString, new  ArrayList<Pair<Integer, Integer>>());
		ISingleMeasureRequestFactory factory = new ISingleMeasureRequestFactory(requestName, countryName, indicatorString, measurementVector);
		ISingleMeasureRequest singleMeasureRequest = factory.createISingleMeasureRequest("default");
		return singleMeasureRequest;
	}


	@Override
	public ISingleMeasureRequest findSingleCountryIndicatorYearRange(List<IMeasurementVector> measurementsVectors) {
		// TODO Auto-generated method stub
		IMeasurementVector measurementVector = null;
		for(int i = 0; i < measurementsVectors.size(); i++) {
			IMeasurementVector temp = measurementsVectors.get(i);
			if(temp.getCountryName().equals(countryName) && temp.getIndicatorString().equals(indicatorString)) {
				measurementVector = temp;
				break;
			}
		}
		List<Pair<Integer, Integer>> pairs = new ArrayList<Pair<Integer, Integer>>();
		if(measurementVector != null)
			pairs = findMeasurements(measurementVector.getMeasurements());
		
		IMeasurementVector newMeasurementVector = new MeasurementVector(countryName, indicatorString, pairs);
 		
		ISingleMeasureRequestFactory factory = new ISingleMeasureRequestFactory(requestName, countryName, indicatorString, newMeasurementVector);
		ISingleMeasureRequest singleMeasureRequest = factory.createISingleMeasureRequest("default");
		return singleMeasureRequest;
	}


	private List<Pair<Integer, Integer>> findMeasurements(List<Pair<Integer, Integer>> measurements) {
		// TODO Auto-generated method stub
		List<Pair<Integer, Integer>> newMeasurements = new ArrayList<Pair<Integer, Integer>>();
		
		
		for(int i = 0; i < measurements.size(); i++) {
			Pair<Integer, Integer> pair = measurements.get(i);
			if(pair.getFirst() >= startYear && pair.getFirst() <= endYear) {
				newMeasurements.add(pair);
			}
		}
		return newMeasurements;
	}


}
