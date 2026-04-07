package com.assignmentone;

public class ReverseString {

	public static void main(String[] args) {

		/*
		 * Write a program that takes a full name string (hardcoded): String fullName =
		 * "  alice marie johnson  "; Trim whitespace, then capitalize the first letter
		 * of each word (use a combination of substring, toUpperCase, and
		 * concatenation). Extract and print: first name, middle name, last name
		 * separately using indexOf and substring. Count how many vowels (a,e,i,o,u —
		 * both upper and lower case) are in the cleaned name. Reverse the string
		 * character by character using a loop and string concatenation.
		 * 
		 * Hint: Use toLowerCase() first before vowel counting so you only need to check
		 * lowercase vowels. Expected Output (sample): Cleaned: Alice Marie Johnson
		 * First: Alice Middle: Marie Last: Johnson Vowel count: 8 Reversed: nosnhoJ
		 * eiraM ecilA
		 */

		String fullName = "  alice marie johnson  ";
		String trimmedName = fullName.trim().toLowerCase();
		System.out.println(trimmedName.length());
		int count = 0;
		for (int i = 0; i < trimmedName.length(); i++) {
			char ch = trimmedName.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;
			}

		}

		System.out.println("Total number of vowels in " + trimmedName + ":" + count);

		String cleanStr = trimmedName.substring(0, 1).toUpperCase() + trimmedName.substring(1, 5) + " "
				+ trimmedName.substring(6, 7).toUpperCase() + trimmedName.substring(7, 11) + " "
				+ trimmedName.substring(12, 13).toUpperCase() + trimmedName.substring(13, 19);

		System.out.println(cleanStr);

		String revStr = "";

		for (int i = cleanStr.length() - 1; i > 0; i--) {
			revStr = revStr + cleanStr.charAt(i);

		}
		System.out.println(revStr);

	}

}
