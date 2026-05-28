package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.math3.util.Pair;
import org.junit.Before;
import org.junit.Test;

import statistics.Regression;

public class RegressionTest {
	private static Regression regression;
	@Before
	public void setUp() throws Exception {
		List<Pair<Integer, Integer>> measurements = new ArrayList<Pair<Integer, Integer>>();
		measurements.add(new Pair<Integer, Integer>(0, 0));
		measurements.add(new Pair<Integer, Integer>(0, 1));
		measurements.add(new Pair<Integer, Integer>(1, 5));
		measurements.add(new Pair<Integer, Integer>(2, 0));
		regression = new Regression(measurements);
	}

	@Test
	public void testToString() {
		regression.calculateRegression();
		String expected = "RegressionResult [intercept=1.3636363636363638, slope=0.18181818181818182, slopeError=1.7533910474532646, Increased Tendency]";
		assertEquals(expected, regression.toString());

	}

}
