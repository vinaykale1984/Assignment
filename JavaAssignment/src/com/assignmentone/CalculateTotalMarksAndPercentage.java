package com.assignmentone;

public class CalculateTotalMarksAndPercentage {

	public static void main(String[] args) {

		/*
		 * 
		 */

		int Maths = 88;
		int Science = 76;
		int English = 92;
		int History = 68;
		int Java = 95;

		int Total = (Maths + Science + English + History + Java);

		double Percentage = ((Total * 100) / 500);

		System.out.println("Total marks is : " + Total);
		System.out.println("Percentage is : " + Percentage);

//		System.out.println(Total);

		if ((Maths >= 40 && Science >= 40 && English >= 40 && History >= 40 && Java >= 40) && (Percentage >= 90)) {
			System.out.println("Grade: A  Status: PASS");
		} else if ((Maths >= 40 && Science >= 40 && English >= 40 && History >= 40 && Java >= 40)
				&& (Percentage >= 80)) {
			System.out.println("Grade: B  Status: PASS");
		} else if ((Maths >= 40 && Science >= 40 && English >= 40 && History >= 40 && Java >= 40)
				&& (Percentage >= 70)) {
			System.out.println("Grade: C  Status: PASS");
		} else if ((Maths >= 40 && Science >= 40 && English >= 40 && History >= 40 && Java >= 40)
				&& (Percentage >= 60)) {
			System.out.println("Grade: D  Status: PASS");
		} else if ((Maths >= 40 && Science >= 40 && English >= 40 && History >= 40 && Java >= 40)
				&& (Percentage >= 50)) {
			System.out.println("Grade: E  Status: PASS");
		} else if ((Maths >= 40 && Science >= 40 && English >= 40 && History >= 40 && Java >= 40)
				&& (Percentage >= 40 && Percentage < 50)) {
			System.out.println("Grade: F  Status: PASS");
		} else if ((Maths < 40 || Science < 40 || English < 40 || History < 40 || Java < 40)) {
			System.out.println("Grade: F  Status: FAIL");
		}

		if (Percentage < 85) {
			System.out.println("Scholarship: Not Eligible");
		}

	}

}
