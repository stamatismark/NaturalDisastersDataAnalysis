package generateReports;

public class IGenerateReportsFactory {
	
	private String requestName;
	private String countryName;
	private String indicatorString;
	private int startYear;
	private int endYear;
	
	
	public IGenerateReportsFactory(String requestName, String countryName, String indicatorString, int startYear,
			int endYear) {
		super();
		this.requestName = requestName;
		this.countryName = countryName;
		this.indicatorString = indicatorString;
		this.startYear = startYear;
		this.endYear = endYear;
	}


	public IGenerateReports createIGenerateReports(String type) {
		if(type.equals("default")) {
			return new GenerateReports(requestName, countryName, indicatorString, startYear, endYear);
		}
		return null;
	}
}
