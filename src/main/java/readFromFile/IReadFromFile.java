package readFromFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import dom2app.IMeasurementVector;

public interface IReadFromFile {
	public List<IMeasurementVector> read()  throws FileNotFoundException, IOException;
}
