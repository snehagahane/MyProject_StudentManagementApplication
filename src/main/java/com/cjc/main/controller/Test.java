package com.cjc.main.controller;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "Sneha";
		String s="";
		for(int i=str.length()-1 ; i>=0 ; i--)
		{
			 s += str.charAt(i);
			
		}
		System.out.print("Reverse String : " +s);
	}

}
