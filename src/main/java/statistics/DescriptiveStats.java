package statistics;

import java.util.List;

import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;


public class DescriptiveStats {
	
	private DescriptiveStatistics stats;
	
	private long count;
	private double minD;
	private double gMean;
	private double mean;
	private double medianD;
	private double maxD;
	private double kurtosis;
	private double stdev;
	private double sumD;
	
	public DescriptiveStats(List<Integer> values) {
		// TODO Auto-generated constructor stub
		stats = new DescriptiveStatistics();
		
		for(int i = 0; i < values.size(); i++) {
			int value = values.get(i);
			stats.addValue(value);
		}
	}

	public void calculateStats() {
		// TODO Auto-generated method stub
		count = stats.getN();
		minD = stats.getMin();
		gMean = stats.getGeometricMean();
		mean = stats.getMean();
		medianD = stats.getPercentile(50);
		maxD = stats.getMax();
		kurtosis = stats.getKurtosis();
		stdev = stats.getStandardDeviation();
		sumD = stats.getSum();
	}
	
	public String toString() {
		String result = "DescriptiveStatsResult [";
		
		result = result + "count=" + count;
		result = result + ", min=" + minD;
		result = result + ", gMean=" + gMean;
		result = result + ", mean=" + mean;
		result = result + ", median=" + medianD;
		result = result + ", max=" + maxD;
		result = result + ", kurtosis=" + kurtosis;
		result = result + ", stdev=" + stdev;
		result = result + ", sum=" + sumD + "]";
				
		return result;
	}
}
