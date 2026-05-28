package data;

import java.util.List;

import org.apache.commons.math3.util.Pair;

import dom2app.IMeasurementVector;
import dom2app.ISingleMeasureRequest;
import statistics.DescriptiveStats;
import statistics.Regression;

public class SingleMeasureRequest implements ISingleMeasureRequest {
	private String requestName;
	private String countryName;
	private String indicatorString;
	private IMeasurementVector answer;
	
	
	public SingleMeasureRequest(String requestName, String countryName, String indicatorString, IMeasurementVector answer) {
		super();
		this.requestName = requestName;
		this.countryName = countryName;
		this.indicatorString = indicatorString;
		this.answer = answer;
	}

	@Override
	public String getRequestName() {
		// TODO Auto-generated method stub
		return requestName;
	}

	@Override
	public String getRequestFilter() {
		// TODO Auto-generated method stub
		return "Country ~ " + countryName +" Indicator: "+indicatorString;
	}

	@Override
	public boolean isAnsweredFlag() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public IMeasurementVector getAnswer() {
		// TODO Auto-generated method stub
		return answer;
	}

	@Override
	public String getDescriptiveStatsString() {
		// TODO Auto-generated method stub
		return answer.getDescriptiveStatsAsString();
	}

	@Override
	public String getRegressionResultString() {
		// TODO Auto-generated method stub
		return answer.getRegressionResultAsString();
	}

	public List<Integer> getValues() {
		// TODO Auto-generated method stub
		return ((MeasurementVector)answer).getValues();
	}

	public void setDescriptiveStats(DescriptiveStats descriptiveStats) {
		// TODO Auto-generated method stub
		((MeasurementVector)answer).setDescriptiveStats(descriptiveStats);
	}

	public List<Pair<Integer, Integer>> getMeasurements() {
		// TODO Auto-generated method stub
		return  ((MeasurementVector)answer).getMeasurements();
	}

	public void setRegression(Regression regression) {
		// TODO Auto-generated method stub
		 ((MeasurementVector)answer).setRegression(regression);
	}

}
