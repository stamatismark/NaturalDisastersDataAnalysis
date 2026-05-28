package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.math3.util.Pair;
import org.junit.Before;
import org.junit.Test;

import data.MeasurementVector;
import statistics.DescriptiveStats;
import statistics.Regression;

public class MeasurementVectorTest {
	private static MeasurementVector measurementVector;
	@Before
	public void setUp() throws Exception {
		measurementVector = new MeasurementVector("Greece", "TOTAK", null);
	}

	@Test
	public void testGetDescriptiveStatsAsString() {
		List<Integer> values = new ArrayList<Integer>();
		values.add(0);
		values.add(1);
		values.add(2);
		
		DescriptiveStats descriptiveStats = new DescriptiveStats(values);
		descriptiveStats.calculateStats();
		measurementVector.setDescriptiveStats(descriptiveStats);
		
		String expected = "DescriptiveStatsResult [count=3, min=0.0, gMean=0.0, mean=1.0, median=1.0, max=2.0, kurtosis=NaN, stdev=1.0, sum=3.0]";
		assertEquals(expected, measurementVector.getDescriptiveStatsAsString());
	}

	
	@Test
	public void testGetRegressionResultAsString() {
		List<Pair<Integer, Integer>> measurements = new ArrayList<Pair<Integer, Integer>>();
		measurements.add(new Pair<Integer, Integer>(0, 0));
		measurements.add(new Pair<Integer, Integer>(0, 1));
		measurements.add(new Pair<Integer, Integer>(1, 5));
		measurements.add(new Pair<Integer, Integer>(2, 0));
		
		Regression regression = new Regression(measurements);
		regression.calculateRegression();
		measurementVector.setRegression(regression);
		
		String expected = "RegressionResult [intercept=1.3636363636363638, slope=0.18181818181818182, slopeError=1.7533910474532646, Increased Tendency]";
		assertEquals(expected, measurementVector.getRegressionResultAsString());
	}

}
