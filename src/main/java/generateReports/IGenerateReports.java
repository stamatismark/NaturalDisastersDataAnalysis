package generateReports;

import java.util.List;

import dom2app.IMeasurementVector;
import dom2app.ISingleMeasureRequest;

public interface IGenerateReports {
	public ISingleMeasureRequest findSingleCountryIndicator(List<IMeasurementVector> measurementsVector);
	public ISingleMeasureRequest findSingleCountryIndicatorYearRange(List<IMeasurementVector> measurementsVector);
}
