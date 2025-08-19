// นายปัญญา สุริวรรณ 663380217-8 sec 1
package sqa.test;

import sqa.main.*;

public class Driver {

	public static void main(String[] args) {

		double original;
		double converted;
		String type1;
		String type2;
		
		// CookingConversionCalculator
		CookingConversionCalculator cookiing = new CookingConversionCalculator();
		original = 10.0;
		
		String choice1 = "liquid";
		type1 = "oz";
		type2 = "ml";
		System.out.println("CookingConversionCalculator");
		System.out.println("convert from " + type1 + " to " + type2 + " by LiquidVolumeConverter");
		converted = cookiing.convert(original, choice1, type1, type2);
		System.out.println(original + " " + type1 + " to " + converted + " " + type2);
		System.out.println();
		
		String choice2 = "mass";
		type1 = "pound";
		type2 = "gram";
		System.out.println("convert from " + type1 + " to " + type2 + " by MassConverter");
		converted = cookiing.convert(original, choice2, type1, type2);
		System.out.println(original + " " + type1 + " to " + converted + " " + type2);
		System.out.println();
		
		String choice3 = "temperature";
		type1 = "celsiusfahrenheit";
		type2 = "fahrenheit";
		System.out.println("convert from " + type1 + " to " + type2 + " by TemperatureConverter");
		converted = cookiing.convert(original, choice3, type1, type2);
		System.out.println(original + " " + type1 + " to " + converted + " " + type2);
		System.out.println();
		
		
		
		// Liquid
		LiquidVolumeConverter liquid = new LiquidVolumeConverter();
		original = 15.0;
		type1 = "pint";
		type2 = "ml";
		System.out.println("LiquidVolumeConverter");
		System.out.println("convert from " + type1 + " to " + type2);
		converted = liquid.convert(original, type1, type2);
		System.out.println(original + " " + type1 + " to " + converted + " " + type2);
		System.out.println();

		// Mass
		MassConverter mass = new MassConverter();
		original = 55.0;
		type1 = "kilogram";
		type2 = "pound";
		System.out.println("MassConverter");
		System.out.println("convert from " + type1 + " to " + type2);
		converted = mass.convert(original, type1, type2);
		System.out.println(original + " " + type1 + " to " + converted + " " + type2);
		System.out.println();

		// Temperature
		TemperatureConverter temp = new TemperatureConverter();
		original = 50.0;
		type1 = "celsiusfahrenheit";
		type2 = "fahrenheit";
		System.out.println("TemperatureConverter");
		System.out.println("convert from " + type1 + " to " + type2);
		converted = temp.convert(original, type1, type2);
		System.out.println(original + " " + type1 + " to " + converted + " " + type2);
	}

}