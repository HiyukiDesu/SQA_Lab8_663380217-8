// นายปัญญา สุริวรรณ 663380217-8 sec 1
package sqa.test;

import sqa.main.MassConverter;

public class stubMass extends MassConverter {
    @Override
	public double convert(double massValue, String fromUnit, String toUnit) {
		return 121.25;
	}
	
	@Override
	public double getConversionFactor(String fromUnit, String toUnit) {
		return 2.204;
	}

}