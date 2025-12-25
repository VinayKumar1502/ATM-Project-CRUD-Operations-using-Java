package com.codegnan.Exceptions;

public class InvalidCardException extends Exception{
	public InvalidCardException (String errorMsg) {
		super(errorMsg);
	}
}
