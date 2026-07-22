package com.linkcode.Multithreading.example;

public class main 
{

	public static void main(String[]args)
	{
		Account acc = new Account(500);
		Wife wife = new Wife(acc);
		Husband husband = new Husband(acc);
		
		wife.start();
		husband.start();
	}
}
