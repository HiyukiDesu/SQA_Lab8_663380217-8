// นายปัญญา สุริวรรณ 663380217-8 sec 1
package sqa.test;

import sqa.main.LiquidVolumeConverter;

public class stubLiquid extends LiquidVolumeConverter {
    @Override
	public double convert(double liquidValue, String fromUnit, String toUnit) {
		return 147.87;
	}
	
	@Override
	public double getConversionFactor(String fromUnit, String toUnit) {
		return 29.57;
	}

}