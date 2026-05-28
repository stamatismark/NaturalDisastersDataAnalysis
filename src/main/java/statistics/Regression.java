package statistics;

import java.util.List;

import org.apache.commons.math3.stat.regression.SimpleRegression;
import org.apache.commons.math3.util.Pair;

public class Regression {
	private SimpleRegression regression;
	
	private double intercept;
	private double slope;
	private double slopeError;
	
	public Regression(List<Pair<Integer, Integer>> measurements) {
		// TODO Auto-generated constructor stub
		regression = new SimpleRegression();
		for(int i = 0; i < measurements.size(); i++) {
			Pair<Integer, Integer> pair = measurements.get(i);
			int year = pair.getFirst();
			int value = pair.getSecond();
			regression.addData(year, value);
		}
	}

	public void calculateRegression() {
		// TODO Auto-generated method stub
		intercept = regression.getIntercept();
		slope = regression.getSlope();
		slopeError = regression.getSlopeStdErr();
	}

	public String toString() {
		//RegressionResult [intercept=-30.68166717003926, slope=0.0160072485653881, slopeError=0.016065033273452895, Tendency stable]
		String result = "RegressionResult [";
		
		result = result + "intercept=" + intercept;
		result = result + ", slope=" + slope;
		result = result + ", slopeError=" + slopeError;
		result = result + ", " + getLabel() + "]";
		return result;
	}

	private String getLabel() {
		// TODO Auto-generated method stub
		if (Double.isNaN(slope))
			return "Tendency Undefined";
		else if(slope > 0.1)
			return "Increased Tendency";
		else if(slope < -0.1)
			return "Decreased Tendency";
		return "Tendency stable";

	}
}
