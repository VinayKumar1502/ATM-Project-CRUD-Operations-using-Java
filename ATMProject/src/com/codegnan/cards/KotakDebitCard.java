package com.codegnan.cards;

import java.util.ArrayList;
import java.util.Collections;

import com.codegnan.Exceptions.InsufficientBalanceException;
import com.codegnan.Exceptions.InsufficientMachineBalanceException;
import com.codegnan.Exceptions.InvalidAmountException;
import com.codegnan.Exceptions.NotAOperatorException;
import com.codegnan.interfaces.IATMservice;

public class KotakDebitCard implements IATMservice{
String name;
long debitCardNumber;
double accountBalance;
int pinNumber;
ArrayList<String>statement;
final String type="user";
int chances;

	public KotakDebitCard(String name, long debitCardNumber, double accountBalance, int pinNumber) {
	super();
	chances=3;
	this.name = name;
	this.debitCardNumber = debitCardNumber;
	this.accountBalance = accountBalance;
	this.pinNumber = pinNumber;
	statement=new ArrayList<>();
}

	@Override
	public String getUserType() throws NotAOperatorException {
		
		return type;
	}

	@Override
	public double withdrawAmount(double wthAmount)
			throws InvalidAmountException, InsufficientBalanceException, InsufficientMachineBalanceException {
		if(wthAmount<=0) {
			throw new InvalidAmountException("You can Enter Zero Amount"+
		"to Withdraw please enter a valid amount");
		}else {
			if(wthAmount%100!=0) {
				throw new InvalidAmountException("Please withdraw Multiplys of 100's");
			}else {
				if(wthAmount>accountBalance) {
					throw new InsufficientBalanceException("you can withdraw more than amount of your account");
				}else {
					accountBalance-=wthAmount;
					statement.add("Debited :"+wthAmount);
					return wthAmount;
				}
			}
		}
	}

	@Override
	public void depositAmount(double dptAmount) throws InvalidAmountException {
		if(dptAmount<=0 ||dptAmount%100!=0) {
			throw new InvalidAmountException("You can't deposit less than zero rupess"+"Deposit Multiples of 100");
			
		}else {
			accountBalance+=dptAmount;
			statement.add("Creadited :"+dptAmount);
		}
	}

	@Override
	public double checkAccountBalance() {
		return accountBalance;
	}

	@Override
	public void changePInNumber(int pinNumber) {
		this.pinNumber=pinNumber;
		
	}

	@Override
	public int getPinNumber() {
		return pinNumber;
	}

	@Override
	public String getUserName() {
		return name;
	}

	@Override
	public void decreasesChances() {
		--chances;
		
	}
	
	@Override
	public int getChances() {
		return chances;
	}

	@Override
	public void resetPinChances() {
		chances=3;
		
	}

	@Override
	public void generateMiniStatement() {
		int count=5;
		if(statement.size()==0) {
		System.out.println("There are no Transactions happend");
		return;
		}
		System.out.println("===============List 5 Transaction===========");
		
		for(String trans:statement) {
			if(count==0) {
				break;
			}
			System.out.println(trans);
			count--;
		}
		Collections.reverse(statement);
	}
	

}
