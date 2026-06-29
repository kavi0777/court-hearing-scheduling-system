package com.wipro.chs.util;

public class SchedulingConflictException
extends Exception {

public SchedulingConflictException(
String message
){

super(message);

}

@Override
public String toString(){

return "SchedulingConflictException : "
+ getMessage();

}

}