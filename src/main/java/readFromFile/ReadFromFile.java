package readFromFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.commons.math3.util.Pair;

import data.MeasurementVector;
import dom2app.IMeasurementVector;

public class ReadFromFile implements IReadFromFile{
	private String filename;
	private String delimeter;
	
	
	public ReadFromFile(String filename, String delimeter) {
		super();
		this.filename = filename;
		this.delimeter = delimeter;
	}


	public List<IMeasurementVector> read() throws FileNotFoundException, IOException{
		FileInputStream inputStream = new FileInputStream(filename);
		Scanner scanner = new Scanner(inputStream);
		
		List<IMeasurementVector> measurementVectors = new ArrayList<IMeasurementVector>();
		String line = scanner.nextLine();
		
		while(scanner.hasNextLine()) {
			line = scanner.nextLine();
			int year = 1980;
			
			String[] tokens = line.split(delimeter);
			String countryName = tokens[1];
			String indicator = tokens[4];
			
			List<Pair<Integer, Integer>> measurements = new  ArrayList<Pair<Integer, Integer>>();
			
			for(int i = 5; i < tokens.length; i++) {
				if(tokens[i].length() > 0) {
					Pair<Integer, Integer> measurement = new Pair<Integer, Integer>(year, Integer.parseInt(tokens[i]));
					measurements.add(measurement);
				}
				else {
					Pair<Integer, Integer> measurement = new Pair<Integer, Integer>(year, 0);
					measurements.add(measurement);
				}
				year++;
			}
			/*for(int i = year; i < 2023; i++) {
				Pair<Integer, Integer> measurement = new Pair<Integer, Integer>(i, 0);
				measurements.add(measurement);
			}*/
			
			MeasurementVector measurementVector = new MeasurementVector(countryName, indicator, measurements);
			measurementVectors.add(measurementVector);
		}
		scanner.close();
		return measurementVectors;
	}
}
