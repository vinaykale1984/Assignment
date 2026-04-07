package com.assignmentone;

public class BillCalculator {

	public static void main(String[] args) {

//		shopping bill calculator with these items (use final for prices): Rice 5kg (Rs.250), Oil 1L (Rs.180), Bread (Rs.45), Milk 2L (Rs.90), Eggs 12pc (Rs.84).

		int Rice = 250;
		int Oil = 180;
		int Bread = 45;
		int Milk = 90;
		int Egg = 84;

		int SubTotal = Rice + Oil + Bread + Milk + Egg;
		double Total = 0;

		if (SubTotal > 500) {
			Total = (SubTotal + (5 / 100));
		} else {
			Total = SubTotal;
		}

		if (Total > 600) {
			Total = Total - (0.1 * Total);
		}

		System.out.println("Grand total is : " + Total);

	}

}
