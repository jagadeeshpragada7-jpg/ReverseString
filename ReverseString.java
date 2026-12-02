package com;

import java.util.Scanner;

public class ReverseString {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String:");
		
		String input = sc.nextLine(); 
		
		String result = "" ; 
		
		for(int i = input.length() - 1 ; i>=0 ; i--) {
			
			result = result + input.charAt(i);
			
		}
			System.out.println(result);
		
	}

}
