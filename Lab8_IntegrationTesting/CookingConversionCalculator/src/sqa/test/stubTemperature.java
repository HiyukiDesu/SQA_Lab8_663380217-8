// นายปัญญา สุริวรรณ 663380217-8 sec 1
package sqa.test;

import sqa.main.TemperatureConverter;

public class stubTemperature extends TemperatureConverter {
    @Override
    public double convert(double value, String fromUnit, String toUnit) {
        return 10.0;
    }
}