package dom2app;

import data.SingleMeasureRequest;

public class ISingleMeasureRequestFactory {
	private String requestName;
	private String countryName;
	private String indicatorString;
	private IMeasurementVector answer;
	
	
	public ISingleMeasureRequestFactory(String requestName, String countryName, String indicatorString, IMeasurementVector answer) {
		super();
		this.requestName = requestName;
		this.countryName = countryName;
		this.indicatorString = indicatorString;
		this.answer = answer;
	}


	public ISingleMeasureRequest createISingleMeasureRequest(String type) {
		if(type.equals("default")) {
			return new SingleMeasureRequest(requestName, countryName, indicatorString, answer);
		}
		return null;
	}
}
