package com.wipro.chs.util;

public class CourtroomUnavailableException
extends Exception {

public CourtroomUnavailableException(
String message
){

super(message);

}

@Override
public String toString(){

return "CourtroomUnavailableException : "
+ getMessage();

}

}