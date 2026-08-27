package example;

import java.util.Scanner;

public class test003 {

	public static void main(String[] args) {
		
		final int MAX_NUMBER = 100;
		Scanner Scanner =new Scanner(System.in);
		
		System.out.println("好きな数字を入力してください");
		
		int number = Scanner.nextInt();
		
		
		if(MAX_NUMBER <number) {
			System.out.println("100より大きい");
		}else {
			System.out.println("100より小さい");
		}

	
	
	System.out.println("名前を入力してください");
	
	String str = Scanner.next();
	
	System.out.println(str+"さんはじめまして");
	
	System.out.println("円周率を小数点２桁まで入力してください");
	
	double ax = Scanner.nextDouble();
	
	if(ax == 3.14) {
		System.out.println("正解");
	}else {
		System.out.println("間違いです。3.14です");
	}
	}
	//System.out.println("名前を入力してください");
	//String str = scanner.next();
	//System.out.println(stn"さんはじめまして");
}
