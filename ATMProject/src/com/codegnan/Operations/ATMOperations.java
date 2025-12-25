package com.codegnan.Operations;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import com.codegnan.Exceptions.IncorrectPinLimitReachedException;
import com.codegnan.Exceptions.InsufficientBalanceException;
import com.codegnan.Exceptions.InsufficientMachineBalanceException;
import com.codegnan.Exceptions.InvalidAmountException;
import com.codegnan.Exceptions.InvalidCardException;
import com.codegnan.Exceptions.InvalidPinException;
import com.codegnan.Exceptions.NotAOperatorException;
import com.codegnan.cards.AxisDebitCard;
import com.codegnan.cards.HDFCDebitCard;
import com.codegnan.cards.KotakDebitCard;
import com.codegnan.cards.OperatorCard;
import com.codegnan.cards.SBIDebitCard;
import com.codegnan.interfaces.IATMservice;

public class ATMOperations {

	//intial ATM Machine Balance
	public static double ATM_MACHINE_BALANCE=1000000.0;
	
	//List to keep ttrack all activiteies performed on the ATM.
	public static ArrayList<String>ACTIVITY=new ArrayList<>();
	
	//Database to map cards numbers to card Objects.
	public static HashMap<Long,IATMservice>database=new HashMap<>();
	
	//flag to idicate if the ATM machine is on or off.
	public static boolean MACHINE_ON=true;
	
	//reference to current card in use.
	public static IATMservice card;
	
	//validate the inserted card by checking aganist the database.
	public static IATMservice validateCard(long cardNumber) throws InvalidCardException {
		if(database.containsKey(cardNumber)) {
			return database.get(cardNumber);
		} else {
			ACTIVITY.add("Accessed by: "+cardNumber+"is Not Compatiable") ;
			throw new InvalidCardException("This is not a valid card");
		}
	}
	//display the activities performed on the atm.
	public static void checkATMMachineActivities() {
		System.out.println("=================Activities performed====================");
		for(String activity:ACTIVITY) {
			System.out.println(activity);
			System.out.println("========================================================");
		}
	}
	//reset the number of pin attempts for a user.
	public static void resetUserAttempts(IATMservice operatorCard) {
		IATMservice card=null;
		long number;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your CArd Number: ");
		number=sc.nextLong();
		try {
			card=validateCard(number);
			card.resetPinChances();//resetting pin attempts for the 
			ACTIVITY.add("Accessed By: "+operatorCard.getUserName()+
					"to reset number of chances for user");
		}catch(InvalidCardException e){
			e.printStackTrace();
		}
	}
	
	//validate user credentials including PIN verification
	public static IATMservice validateCredentials(long cardNumber, int pinNumber) throws InvalidCardException, IncorrectPinLimitReachedException, InvalidPinException {
		if(database.containsKey(cardNumber)) {
			card=database.get(cardNumber);
		}else {
			throw new InvalidCardException("This card is not a valid card");
		}
		try {
		if(card.getUserType().equals("operator")) {
			if(card.getPinNumber()!=pinNumber) {
			throw new InvalidPinException("Dear operator." + "please enter correct PIn number");	
			}else {
		}
		}
		}catch(NotAOperatorException | InvalidPinException e) {
			e.printStackTrace();
	} 
	//validate pin and handle incorrect attempts.
	if(card.getChances()<=0) {
		throw new IncorrectPinLimitReachedException("you have reached worng limit of pin number.");
	}
	if (card.getPinNumber()!=pinNumber) {
		card.decreasesChances();
		throw new InvalidPinException("You have entered a worng pin");
	}else {
		return card;
	}
}
	public static void withdrawAmount(double amount) throws InsufficientMachineBalanceException {
		if(amount>ATM_MACHINE_BALANCE) {
			throw new InsufficientMachineBalanceException("InSufficient Cash in the MAchine");
		}
	}

	public static void validateDepositAmount(double amount) throws InvalidAmountException, InsufficientMachineBalanceException {
		if(amount%100!=0) {
			throw new InvalidAmountException("Please deposit amounts in multiples of 100.");
		}
	if (amount+ATM_MACHINE_BALANCE>2000000.0d) {
		ACTIVITY.add("Unable to deposit cash in the machine");
		throw new InsufficientMachineBalanceException("You can't deposit cash as the limit of the machine is reached");
	}
	
}
	//Operations avilable in operator mode.
	public static void operatorMode(IATMservice card) {
		Scanner sc=new Scanner(System.in);
		double amount;
		boolean flag=true;
		while(flag) {
			System.out.println("Operator Mode :Operator Name: "+card.getUserName());
			System.out.println("||=======================================================");
			System.out.println("||            1.Switch Off the Mission  ||");
			System.out.println("||            2.To Check the ATM Machine Balance  ||");
			System.out.println("||            3.Deposit cash In the Machine  ||");
			System.out.println("||            4.Reset the User Pin Attempts  ||");
			System.out.println("||            5.To Check Activities Performed in the mission  ||");
			System.out.println("||            6.Exit Operator Mode  ||");
			System.out.println("Please Enter Your choice: ");
			int option=sc.nextInt();
			switch(option) {
			case 1:
				MACHINE_ON=false;//initial Off
				ACTIVITY.add("Accessed by :"+card.getUserName()+
						"Activity Performed .Switching of the ATM machine");
				flag=false;
				break;
			case 2:
				ACTIVITY.add("Accessed by :"+card.getUserName()+
						"Activity Performed .Checking ATM Machine Balance");
				System.out.println("The Balance of ATM Machine is:"+ATM_MACHINE_BALANCE+"is Avalaible");
				break;
			case 3:
				System.out.println("Enetr the Amount to deposit");
				amount=sc.nextDouble();
				try {
					validateDepositAmount(amount);
					ATM_MACHINE_BALANCE+=amount;
					ACTIVITY.add("Accessed by :"+card.getUserName()+"Activity Performed. Depositing cash in the MAchine");
				System.out.println("===============================================");
				System.out.println("=========CAsh Added in the ATM MAchine==============");
				System.out.println("=========================================");
				}catch(InvalidAmountException | InsufficientMachineBalanceException e) {
					e.printStackTrace();
				}
				break;
			case 4:
				resetUserAttempts(card);//resets users pin attemepts
				System.out.println("=========================================");
				System.out.println("===========User attempts are reset");
				System.out.println("==================================================");
				ACTIVITY.add("Accessed by :"+card.getUserName()+
						"Activity Performed .resetting the pin attempts for user");
				break;
			case 5:
				checkATMMachineActivities();
				break;
			case 6:
				flag=false;
				break;
			default:
					System.out.println("You are Entered a Wrong Option");
			}
		}
	}
	public  static void main(String[]args) throws NotAOperatorException {
		database.put(7780114767L, new AxisDebitCard("Vinay",7780114767L,50000.0,6666));
		database.put(9346347574L, new HDFCDebitCard("Visnu",9346347574L,40000.0,7666));
		database.put(9876543210L, new KotakDebitCard("Bhanu",9876543210L,30000.0,8666));
		database.put(9876543211L, new SBIDebitCard("Chandu",9876543211L,20000.0,9666));
		database.put(1111111111L, new OperatorCard(1111111111L,1111,"Operator1"));
		Scanner sc=new Scanner(System.in);
		long cardNumber=0;
		double depositAmount=0.0;
		double withdrawAmount=0.0;
		int pin=0;
		//Main loop fro ATM Operations
		while(MACHINE_ON) {
			System.out.println("Please Eneter the debit Card Number");
			cardNumber=sc.nextLong();
			System.out.println("Enter pin number:");
			pin=sc.nextInt();
			try {
				card=validateCredentials(cardNumber,pin);
				if(card==null) {
					System.out.println("Card Validation faild");
					continue;
				}
				ACTIVITY.add("Accessed by:"+card.getUserName()+"status : Accesse Approved");
				if(card.getUserType().equals("operator")) {
					operatorMode(card);
					continue;
				}
				while(true) {
					System.out.println("User Mode :"+card.getUserName());
					System.out.println("||=======================================||");
					System.out.println("||============1.Withdraw Amount===========||");
					System.out.println("||============2.Deposit Amount==========||");
					System.out.println("||============3.Check Balance============||");
					System.out.println("||============4.Change pin============||");
					System.out.println("||============5.Mini statement===============||");
					System.out.println("||=======================================||");
					System.out.println("Enter your choice");
					int option=sc.nextInt();
					try {
						switch(option) {
						case 1:
					System.out.println("Please Enter The amount to withdraw");
					withdrawAmount=sc.nextDouble();
					card.withdrawAmount(withdrawAmount);
					ATM_MACHINE_BALANCE-=withdrawAmount;
					
			
					ACTIVITY.add("Accessed by:"+card.getUserName()+"Activity:"+
					"Amount Withdrawn"+withdrawAmount+"From Machine");
					break;
					case 2:
						System.out.println("Please Enter the amount to Deposit");
						depositAmount=sc.nextDouble();
						validateDepositAmount(depositAmount);
						ATM_MACHINE_BALANCE+=depositAmount;
						card.depositAmount(depositAmount);
						ACTIVITY.add("Accessed by:"+card.getUserName()+"activity:"+"amount deposied"+depositAmount+"from machine");
						break;
					case 3:
						System.out.println(" your account balence is:+");
						card.checkAccountBalance();
						ACTIVITY.add("Accessed by:"+card.getUserName()+"activity:"+"checking the balence");
						break;
					case 4:
						System.out.println("enter the new pin");
						pin=sc.nextInt();
						card.changePInNumber(pin);
						ACTIVITY.add("Accessed by:"+card.getUserName()+"activity:"+"changed the pin");
						break;
					case 5:
						ACTIVITY.add("Accessed by:"+card.getUserName()+"activity:"+"Generating statement");
						card.generateMiniStatement();
						break;
					default:
						System.out.println("you have entered a wrong option");
						break;
						}
						System.out.println("Do you want to continue?(Y/N)");
						String nextOption=sc.next();
						if(nextOption.equalsIgnoreCase("n")) {
						break;	
						}
					}catch (InvalidAmountException | InsufficientBalanceException | InsufficientMachineBalanceException e) {
						e.printStackTrace();
				}
			}
		}catch(InvalidPinException | InvalidCardException | IncorrectPinLimitReachedException e) {
			e.printStackTrace();
		}
	}
		System.out.println("=======================================================");
		System.out.println("==============Thank You For Using HDFC ATM MAchine=========================");
		System.out.println("=======================================================");
	}
}