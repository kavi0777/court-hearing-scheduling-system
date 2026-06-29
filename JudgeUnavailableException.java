package com.wipro.chs.util;

public class JudgeUnavailableException
extends Exception {

public JudgeUnavailableException(
String message
){

super(message);

}

@Override
public String toString(){

return "JudgeUnavailableException : "
+ getMessage();

}

}