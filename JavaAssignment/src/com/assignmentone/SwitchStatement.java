package com.assignmentone;

public class SwitchStatement {

	public static void main(String[] args) {

		String light = "Yellow"; // enter Red, Yellow, Green

		switch (light) {
		case "Red":
			System.out.println("STOP — Do not proceed.");
			break;
		case "Yellow":
			System.out.println("CAUTION — Prepare.");
			break;
		case "Green":
			System.out.println("GO — Proceed safely.");
			break;
		default:
			System.out.println("UNKNOWN signal — treat as Red.");

		}

	}

}
