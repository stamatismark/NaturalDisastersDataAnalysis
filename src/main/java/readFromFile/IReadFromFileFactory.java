package readFromFile;

public class IReadFromFileFactory {
	private String filename;
	private String delimeter;
	
	
	public IReadFromFileFactory(String filename, String delimeter) {
		super();
		this.filename = filename;
		this.delimeter = delimeter;
	}


	public IReadFromFile createReadFromFile(String type) {
		if(type.equals("\t")) {
			return new ReadFromFile(filename, delimeter);
		}
		return null;
	}
}
