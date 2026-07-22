package com.linkcode.Multithreading.example;

public class Wife extends Thread
{
	Account acc;
	
	public Wife(Account a)
	{
		this.acc = a;
	}
	
	public void run()
	{
		acc.withdraw(50000);
		acc.deposit(100);
	}
}
