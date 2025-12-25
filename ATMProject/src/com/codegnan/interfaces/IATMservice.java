package com.codegnan.interfaces;

import com.codegnan.Exceptions.InsufficientBalanceException;
import com.codegnan.Exceptions.InsufficientMachineBalanceException;
import com.codegnan.Exceptions.InvalidAmountException;
import com.codegnan.Exceptions.NotAOperatorException;

public interface IATMservice {
	//to get the user type wheater the user is operator or normal user
public abstract String getUserType()throws NotAOperatorException;


//to withdraw an amount;
//1>will throw InvalidAmountException if the amount is not a vaild denomination.
//2>will throw InsufficientBalanceException if thr customer has Insufficinet amount in his/her
//3>will throw InsufficientMachineBalanceException if machine has insufficient cash
public abstract double withdrawAmount(double wthAmount)throws 
InvalidAmountException,InsufficientBalanceException,
InsufficientMachineBalanceException;

//to deposit the amount
public abstract void depositAmount(double dptAmount)throws InvalidAmountException;


//to check your account balance
public abstract double checkAccountBalance();

//to change pin number
public abstract void changePInNumber(int pinNumber);

//to get the pin number
public abstract int getPinNumber();

//to get the userName
public abstract String getUserName();

//to get the no of chances while user enter the wrong pin number
public abstract void decreasesChances();

public abstract int getChances();

//to reset the pin number chances by bank opereater
public abstract void resetPinChances();

//to getthe MiniStatements of an account.
public abstract void generateMiniStatement();

}
