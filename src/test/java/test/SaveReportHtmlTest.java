package test;

import static org.junit.Assert.*;

import java.io.IOException;

import org.junit.Before;
import org.junit.Test;

import dom2app.ISingleMeasureRequest;
import engine.MainController;
import saveReports.SaveReportHtml;

public class SaveReportHtmlTest {
	private static ISingleMeasureRequest singleMeasureRequest;
	@Before
	public void setUp() throws Exception {
		MainController mainController = new MainController();
		mainController.load("src/test/resources/input/_ClimateRelatedDisastersFull.tsv", "\t");
		singleMeasureRequest = mainController.findSingleCountryIndicator("GR-TOT", "Greece", "TOTAL");
	}

	@Test
	public void testSaveReport() {
		SaveReportHtml saveReportHtml = new SaveReportHtml("test.txt");
		try {
			assertEquals(149, saveReportHtml.saveReport(singleMeasureRequest));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
