package com.linkcode.Multithreading.example;

public class Account
{
	double balance;
	
	public Account(double bal)
	{
		this.balance = bal;
	}
	
	public synchronized void  withdraw(double amount)
	{
		System.out.println("Withdrawing "+ amount);
		this.balance -=amount;
		checkbalance();
	}
	
	public synchronized void deposit(double amount)
	{
		System.out.println("Depositing " + amount);
		this.balance += amount;
		checkbalance();
	}
	
	public void checkbalance()
	{
		System.out.println("Avaliable balance is : "+ this.balance);
	}
}
