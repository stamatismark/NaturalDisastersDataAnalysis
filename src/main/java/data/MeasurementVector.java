package data;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.math3.util.Pair;

import dom2app.IMeasurementVector;
import statistics.DescriptiveStats;
import statistics.Regression;

public class MeasurementVector implements IMeasurementVector {
	
	private String countryName;
	private String indicator;
	private List<Pair<Integer, Integer>> measurements;
	private DescriptiveStats descriptiveStats;
	private Regression regression;

	public MeasurementVector(String countryName, String indicator, List<Pair<Integer, Integer>> measurements) {
		super();
		this.countryName = countryName;
		this.indicator = indicator;
		this.measurements = measurements;
	}

	@Override
	public String getCountryName() {
		// TODO Auto-generated method stub
		return countryName;
	}

	@Override
	public String getIndicatorString() {
		// TODO Auto-generated method stub
		return indicator;
	}

	@Override
	public List<Pair<Integer, Integer>> getMeasurements() {
		// TODO Auto-generated method stub
		return measurements;
	}

	@Override
	public String getDescriptiveStatsAsString() {
		// TODO Auto-generated method stub
		if(descriptiveStats == null)
			return "Not calculated yet";
		return descriptiveStats.toString();
	}

	@Override
	public String getRegressionResultAsString() {
		// TODO Auto-generated method stub
		if(regression == null)
			return "Not calculated yet";
		return regression.toString();
	}

	public DescriptiveStats getDescriptiveStats() {
		return descriptiveStats;
	}

	public void setDescriptiveStats(DescriptiveStats descriptiveStats) {
		this.descriptiveStats = descriptiveStats;
	}

	
	public Regression getRegression() {
		return regression;
	}

	public void setRegression(Regression regression) {
		this.regression = regression;
	}

	public List<Integer> getValues() {
		// TODO Auto-generated method stub
		List<Integer> values = new ArrayList<Integer>();
		for(int i = 0; i < measurements.size(); i++) {
			Pair<Integer, Integer> pair = measurements.get(i);
			values.add(pair.getSecond());
		}
		return values;
	}
	
}
