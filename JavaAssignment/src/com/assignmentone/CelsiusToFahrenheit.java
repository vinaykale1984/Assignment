package com.assignmentone;

public class CelsiusToFahrenheit {

	public static void main(String[] args) {

		// Write a program that converts Celsius to Fahrenheit AND Kelvin. Formula: F =
		// (C * 9/5) + 32, K = C + 273.15.

		double Celsius = 60;

		double Fahrenheit = (Celsius * 9 / 5);

		double kelvin = Celsius + 273.15;

		System.out.println("Converted value of Celsius to Fahrenheit : " + Fahrenheit + " F ");

		System.out.println("Converted value of Celsius to Kelvin : " + kelvin + " K ");

	}

}
