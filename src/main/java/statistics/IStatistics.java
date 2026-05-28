package statistics;

import java.util.List;

import org.apache.commons.math3.util.Pair;

public interface IStatistics {
	public DescriptiveStats calculateDescriptiveStats(List<Integer> values);
	public Regression calculateRegression(List<Pair<Integer, Integer>> measurements);
	
}
