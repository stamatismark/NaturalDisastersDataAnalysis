package test;

import static org.junit.Assert.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import dom2app.IMeasurementVector;
import readFromFile.IReadFromFile;
import readFromFile.IReadFromFileFactory;

public class ReadFromFileTest {

	@Before
	public void setUp() throws Exception {
	}

	@Test
	public void testRead() {
		IReadFromFileFactory factory = new IReadFromFileFactory("src/test/resources/input/_ClimateRelatedDisastersFull.tsv", "\t");
		IReadFromFile readFromFile = factory.createReadFromFile("\t");
		
		try {
			List<IMeasurementVector> measurementVectors = readFromFile.read();
			assertEquals(970, measurementVectors.size());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void testReadFileNotFound() {
		IReadFromFileFactory factory = new IReadFromFileFactory("src/_ClimateRelatedDisastersFull.tsv", "\t");
		IReadFromFile readFromFile = factory.createReadFromFile("\t");
		
		assertThrows(FileNotFoundException.class, ()->readFromFile.read());
	}

}
