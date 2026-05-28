package saveReports;

import java.io.IOException;

import dom2app.ISingleMeasureRequest;

public interface ISaveReport {
	public int saveReport(ISingleMeasureRequest singleMeasureRequest)  throws IOException;
}
