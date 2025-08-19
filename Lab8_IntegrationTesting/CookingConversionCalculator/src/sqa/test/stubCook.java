// นายปัญญา สุริวรรณ 663380217-8 sec 1
package sqa.test;

import sqa.main.CookingConversionCalculator;

public class stubCook extends CookingConversionCalculator{
	@Override
	public double convert(double value, String choice, String fromUnit, String toUnit) {
		return 20.0;
	}

}