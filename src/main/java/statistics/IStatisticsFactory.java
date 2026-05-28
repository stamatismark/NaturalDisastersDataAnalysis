package statistics;

public class IStatisticsFactory {
	public IStatistics createStatistics(String type) {
		if(type.equals("default"))
			return new Statistics();
		return null;
	}
}
