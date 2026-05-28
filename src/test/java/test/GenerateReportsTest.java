package test;

import static org.junit.Assert.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import dom2app.IMeasurementVector;
import dom2app.ISingleMeasureRequest;
import engine.MainController;
import generateReports.IGenerateReports;
import generateReports.IGenerateReportsFactory;

public class GenerateReportsTest {

	private List<IMeasurementVector> measurementsVector;
	@Before
	public void setUp() {
		MainController mainController = new MainController();
		try {
			measurementsVector = mainController.load("src/test/resources/input/_ClimateRelatedDisastersFull.tsv", "\t");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	@Test
	public void testFindSingleCountryIndicator() {
		IGenerateReportsFactory factory = new IGenerateReportsFactory("GR-TOT", "Greece", "TOTAL", 0, 0);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicator(measurementsVector);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals("Country ~ Greece Indicator: TOTAL", singleMeasureRequest.getRequestFilter());
		assertEquals(43, singleMeasureRequest.getAnswer().getMeasurements().size());
	}


	@Test
	public void testFindSingleCountryIndicatorWrongCountry() {		

		IGenerateReportsFactory factory = new IGenerateReportsFactory("GR-TOT", "NoCountry", "TOTAL", 0, 0);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicator(measurementsVector);
		
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(0, singleMeasureRequest.getAnswer().getMeasurements().size());
	}
	
	
	@Test
	public void testFindSingleCountryIndicatorYearRange() {
		IGenerateReportsFactory factory = new IGenerateReportsFactory("GR-TOT", "Greece", "TOTAL", 1980, 2000);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicatorYearRange(measurementsVector);
		
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals("Country ~ Greece Indicator: TOTAL", singleMeasureRequest.getRequestFilter());
		assertEquals(21, singleMeasureRequest.getAnswer().getMeasurements().size());
	}

	@Test
	public void testFindSingleCountryYearRangeIndicatorWrongCountry() {		
		IGenerateReportsFactory factory = new IGenerateReportsFactory("GR-TOT", "NoCountry", "TOTAL", 1985, 2000);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicatorYearRange(measurementsVector);
		
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(0, singleMeasureRequest.getAnswer().getMeasurements().size());
	}
	
	@Test
	public void testFindSingleCountryYearRangeDifferentRange() {		
		
		IGenerateReportsFactory factory = new IGenerateReportsFactory("GR-TOT", "Greece", "TOTAL", 1970, 2020);
		IGenerateReports generateReports = factory.createIGenerateReports("default");
		
		ISingleMeasureRequest singleMeasureRequest = generateReports.findSingleCountryIndicatorYearRange(measurementsVector);
		
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(41, singleMeasureRequest.getAnswer().getMeasurements().size());
		
		factory = new IGenerateReportsFactory("GR-TOT", "Greece", "TOTAL", 1990, 2030);
		generateReports = factory.createIGenerateReports("default");
		
		singleMeasureRequest = generateReports.findSingleCountryIndicatorYearRange(measurementsVector);
		assertEquals("GR-TOT", singleMeasureRequest.getRequestName());
		assertEquals(33, singleMeasureRequest.getAnswer().getMeasurements().size());
		
	}
	
}
