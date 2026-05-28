package statistics;

import java.util.List;

import org.apache.commons.math3.util.Pair;

public class Statistics implements IStatistics {

	@Override
	public DescriptiveStats calculateDescriptiveStats(List<Integer> values) {
		// TODO Auto-generated method stub
		DescriptiveStats descriptiveStats = new DescriptiveStats(values);
		descriptiveStats.calculateStats();
		return descriptiveStats;
	}

	@Override
	public Regression calculateRegression(List<Pair<Integer, Integer>> measurements) {
		// TODO Auto-generated method stub
		Regression regression = new Regression(measurements);
		regression.calculateRegression();
		return regression;
	}

}
