package com.wipro.chs.util;

public class HearingNotFoundException
extends Exception {

public HearingNotFoundException(
String message
){

super(message);

}

@Override
public String toString(){

return "HearingNotFoundException : "
+ getMessage();

}

}