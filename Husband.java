package com.linkcode.Multithreading.example;

public class Husband extends Thread
{
	Account acc;
	
	public Husband(Account a)
	{
		this.acc=a;
	}
	
	public void run()
	{
		acc.deposit(50000);
		acc.deposit(500);
	}
	
}
