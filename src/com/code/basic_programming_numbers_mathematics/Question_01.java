package com.code.basic_programming_numbers_mathematics;

import java.util.Scanner;

public class Question_01 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please Enter the Number");
		System.out.println("Entered Number is "+(sc.nextInt()%2==0 ? "Even" :"Odd"));
		
		sc.close();

	}

}
