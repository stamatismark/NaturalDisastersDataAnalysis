package test;

import static org.junit.Assert.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

import dom2app.IMeasurementVector;
import dom2app.ISingleMeasureRequest;
import engine.MainController;

public class MainControllerTest {
	private static MainController mainController = new MainController();
	
	@Before
	public void setUp()  {
		try {
			mainController = new MainController();
			mainController.load("src/test/resources/input/_ClimateRelatedDisastersFull.tsv", "\t");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test
	public void testLoad() {
		try {
			List<IMeasurementVector> measurementVectors = mainController.load("src/test/resources/input/_ClimateRelatedDisastersFull.tsv", "\t");
			assertEquals(970, measurementVectors.size());
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Test
	public void testLoadFileNotFound() {
		assertThrows(FileNotFoundException.class, ()->mainController.load("src/_ClimateRelatedDisastersFull.tsv", "\t"));
	}
	
	@Test
	public void testFindSingleCountryIndicator() {		
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals("Country ~ Greece Indicator: TOTAL", singleMeasureRequest.getRequestFilter());
		assertEquals(43, singleMeasureRequest.getAnswer().getMeasurements().size());
	}

	@Test
	public void testFindSingleCountryIndicatorEmptyString() {		
		
		assertThrows(IllegalArgumentException.class, ()->mainController.findSingleCountryIndicator("", "Greece", "TOTAL"));
		assertThrows(IllegalArgumentException.class, ()->mainController.findSingleCountryIndicator("GR-TOT", "", "TOTAL"));
		assertThrows(IllegalArgumentException.class, ()->mainController.findSingleCountryIndicator("GR-TOT", "Greece", ""));
	}
	
	@Test
	public void testFindSingleCountryIndicatorWrongCountry() {		
		
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "NoCountry", "TOTAL");
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(0, singleMeasureRequest.getAnswer().getMeasurements().size());
	}
	
	
	@Test
	public void testFindSingleCountryIndicatorYearRange() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1980, 2000);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals("Country ~ Greece Indicator: TOTAL", singleMeasureRequest.getRequestFilter());
		assertEquals(21, singleMeasureRequest.getAnswer().getMeasurements().size());
	}

	@Test
	public void testFindSingleCountryIndicatorYearRangeEmptyString() {		
		
		assertThrows(IllegalArgumentException.class, ()->mainController.findSingleCountryIndicatorYearRange("", "Greece", "TOTAL", 1985, 2020));
		assertThrows(IllegalArgumentException.class, ()->mainController.findSingleCountryIndicatorYearRange("GR-TOT", "", "TOTAL", 1985, 2020));
		assertThrows(IllegalArgumentException.class, ()->mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "", 1985, 2020));
	}
	
	@Test
	public void testFindSingleCountryYearRangeIndicatorWrongCountry() {		
		
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "NoCountry", "TOTAL", 1985, 2020);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(0, singleMeasureRequest.getAnswer().getMeasurements().size());
	}
	
	@Test
	public void testFindSingleCountryYearRangeDifferentRange() {		
		
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1970, 2020);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(41, singleMeasureRequest.getAnswer().getMeasurements().size());
		
		singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1990, 2030);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(33, singleMeasureRequest.getAnswer().getMeasurements().size());
		
	}
	
	@Test
	public void testGetAllRequestNames() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1970, 2020);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(41, singleMeasureRequest.getAnswer().getMeasurements().size());
		
		singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT2", "Greece", "TOTAL", 1990, 2030);
		
		assertEquals(33, singleMeasureRequest.getAnswer().getMeasurements().size());
		
		Set<String> names = mainController.getAllRequestNames();
		
		assertEquals(2, names.size());
		
	}

	@Test
	public void testGetRequestByName() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1970, 2020);	
		
		ISingleMeasureRequest request = mainController.getRequestByName("GR-TOT");
		assertNotNull(request);
		assertEquals("GR-TOT", request.getRequestName());
	}

	@Test
	public void testGetRequestByNameWrongName() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");	
		
		ISingleMeasureRequest request = mainController.getRequestByName("GR-TOT3");
		assertNull(request);
	}
	
	@Test
	public void testGetRegression() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");	
		
		ISingleMeasureRequest request = mainController.getRegression("GR-TOT");
		String expected = "RegressionResult [intercept=-30.68166717003926, slope=0.0160072485653881, slopeError=0.016065033273452895, Tendency stable]";
		
		assertEquals(expected, request.getRegressionResultString());
	}

	@Test
	public void testGetRegressionWrongRequest() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");	
		
		ISingleMeasureRequest request = mainController.getRegression("GR-TOT2");
		String expected = null;
		
		assertNull(request);
	}
	
	@Test
	public void testGetRegressionNoData() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1920, 1930);	
		
		ISingleMeasureRequest request = mainController.getRegression("GR-TOT");
		String expected = null;
		
		assertNull(request);
	}
	@Test
	public void testGetDescriptiveStats() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");	
		
		ISingleMeasureRequest request = mainController.getDescriptiveStats("GR-TOT");
		String expected = "DescriptiveStatsResult [count=43, min=0.0, gMean=0.0, mean=1.3488372093023255, median=1.0, max=5.0, kurtosis=1.2166134525756198, stdev=1.3071911167558325, sum=58.0]";
		
		assertEquals(expected, request.getDescriptiveStatsString());
	}

	@Test
	public void testGetDescriptiveStatsWrongRequest() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");	
		
		ISingleMeasureRequest request = mainController.getDescriptiveStats("GR-TOT2");
		
		assertNull(request);
	}
	
	@Test
	public void testGetDescriptiveStatsNoData() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicatorYearRange("GR-TOT", "Greece", "TOTAL", 1920, 1930);		
		
		ISingleMeasureRequest request = mainController.getDescriptiveStats("GR-TOT");
		
		assertNull(request);
	}
	
	@Test
	public void testReportToFileTXT() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
		
		try {
			assertEquals(48, mainController.reportToFile("test.txt", "GR-TOT", "text"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Test
	public void testReportToFileMD() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
		
		try {
			assertEquals(52, mainController.reportToFile("test.md", "GR-TOT", "md"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	@Test
	public void testReportToFileHTML() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
		
		try {
			assertEquals(149, mainController.reportToFile("test.html", "GR-TOT", "html"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Test
	public void testReportToFileWrongType() {
		ISingleMeasureRequest singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
		
		try {
			assertEquals(-1, mainController.reportToFile("test.html", "GR-TOT", "test"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
