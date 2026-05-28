package test;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.Before;
import org.junit.Test;

import dom2app.ISingleMeasureRequest;
import engine.MainController;
import saveReports.SaveReportTXT;

public class SaveReportTXTTest {
	private static ISingleMeasureRequest singleMeasureRequest;
	@Before
	public void setUp() throws Exception {
		MainController mainController = new MainController();
		mainController.load("src/test/resources/input/_ClimateRelatedDisastersFull.tsv", "\t");
		singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
		
	}

	@Test
	public void testSaveReport() {
		SaveReportTXT saveReportTXT = new SaveReportTXT("test.txt");
		try {
			assertEquals(48, saveReportTXT.saveReport(singleMeasureRequest));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
