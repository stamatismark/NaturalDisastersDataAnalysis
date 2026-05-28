package test;

import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import statistics.DescriptiveStats;

public class DescriptiveStatsTest {
	private static DescriptiveStats descriptiveStats;
	@Before
	public void setUp() throws Exception {
		List<Integer> values = new ArrayList<Integer>();
		values.add(0);
		values.add(1);
		values.add(2);
		
		descriptiveStats = new DescriptiveStats(values);
		
	}

	@Test
	public void testToString() {
		descriptiveStats.calculateStats();
		String expected = "DescriptiveStatsResult [count=3, min=0.0, gMean=0.0, mean=1.0, median=1.0, max=2.0, kurtosis=NaN, stdev=1.0, sum=3.0]";
		assertEquals(expected, descriptiveStats.toString());
	}

}
