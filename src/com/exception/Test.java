package com.exception;

public class Test {
	
	double balance = 1000;
	
	void deposite(double amount) {
		if(amount > 0) {
			balance += amount;
			System.out.println("Deposited..."+balance);
		}else {
			throw new InvalidAmountException("Amount should be greater than  0");
		}
	}
	void withraw(double amount) {
		if(amount > 0) {
			if(amount <=balance) {
				balance -=amount;
				System.out.println("Withdrown."+balance);
				
			}else {
				throw new InsufficientBalanceException("Insufficient amount in your bank");
			}
			
		}else {
			throw new InvalidAmountException("Amount should be greater than  0");
		}
	}
	
	void checkAge() {
		int age = 14;
		
		if(age >=18) {
			System.out.println("Eligible for Driving");
			
		}else {
			throw new AgeNotValidException("Not Eligible for driving");
		}
	}
	public static void main(String[] args) {
		
		Test test = new Test() ;
		try {
	//	test.checkAge();
		//	test.deposite(0);
			test.withraw(5000);
		}catch( AgeNotValidException| InvalidAmountException | InsufficientBalanceException a) {
			System.out.println(a.getMessage());
			
		}
		
	}
	
	
}





