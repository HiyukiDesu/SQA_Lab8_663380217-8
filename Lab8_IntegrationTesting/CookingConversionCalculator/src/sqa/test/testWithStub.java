// นายปัญญา สุริวรรณ 663380217-8 sec 1
package sqa.test;

import org.junit.jupiter.api.Test;

import sqa.main.TemperatureConverter;

import static org.junit.jupiter.api.Assertions.*;

class testWithStub {

	@Test
	void testCookingconvert() {
		stubCook stub = new stubCook();
		assertEquals(20, stub.convert(68, "temperature", "fahrenheit", "celsius"));
	}
	
	@Test
	void testLiquidconvert() {
		stubLiquid stub = new stubLiquid();
		assertEquals(147.87, stub.convert(5, "oz", "ml"));
	}
	
	@Test
	void testLiquidgetConversionFactor() {
		stubLiquid stub = new stubLiquid();
		assertEquals(29.57, stub.getConversionFactor("oz", "ml"));
	}
	
	@Test
	void testMassconvert() {
		stubMass stub = new stubMass();
		assertEquals(121.25, stub.convert(10, "kilogram", "pound"));
	}
	
	@Test
	void testMassgetConversionFactor() {
		stubMass stub = new stubMass();
		assertEquals(2.204, stub.getConversionFactor("kilogram", "pound"));
	}
	
	@Test
	void testTemperatureconvert() {
		stubTemperature stub = new stubTemperature();
		assertEquals(10.0, stub.convert(50.0, "fahrenheit", "celsius"));
	}
	
}