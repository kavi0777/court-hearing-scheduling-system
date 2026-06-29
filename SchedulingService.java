package com.wipro.chs.service;

import java.util.ArrayList;

import com.wipro.chs.entity.*;
import com.wipro.chs.util.*;

public class SchedulingService {

private ArrayList<Case> cases;
private ArrayList<Hearing> hearings;

public SchedulingService(
ArrayList<Case> cases,
ArrayList<Hearing> hearings
){

this.cases=cases;
this.hearings=hearings;

}

public boolean validateCase(
String caseId
)
throws InvalidCaseException{

for(Case c:cases){

if(
c.getCaseId()
.equals(caseId)
){

return true;

}

}

throw new InvalidCaseException(
"Case ID not found"
);

}



public boolean checkJudgeAvailability(

String judgeId,
String date,
String timeSlot

)

throws JudgeUnavailableException{

for(Hearing h:hearings){

if(

h.getJudgeId()
.equals(judgeId)

&&

h.getDate()
.equals(date)

&&

h.getTimeSlot()
.equals(timeSlot)

){

throw new JudgeUnavailableException(
"Judge already booked"
);

}

}

return true;

}



public boolean checkRoomAvailability(

String roomId,
String date,
String timeSlot

)

throws CourtroomUnavailableException{

for(Hearing h:hearings){

if(

h.getRoomId()
.equals(roomId)

&&

h.getDate()
.equals(date)

&&

h.getTimeSlot()
.equals(timeSlot)

){

throw new CourtroomUnavailableException(
"Room already booked"
);

}

}

return true;

}



public Hearing scheduleHearing(

String caseId,
String judgeId,
String roomId,
String date,
String timeSlot

)

throws Exception{


validateCase(
caseId
);

checkJudgeAvailability(
judgeId,
date,
timeSlot
);

checkRoomAvailability(
roomId,
date,
timeSlot
);

String hearingId=

"H"

+

(
hearings.size()+1
);

Hearing h=

new Hearing(

hearingId,
caseId,
judgeId,
roomId,
date,
timeSlot

);

hearings.add(h);

return h;

}



public void cancelHearing(

String hearingId

)

throws HearingNotFoundException{

boolean found=false;

for(

int i=0;

i<hearings.size();

i++

){

if(

hearings.get(i)
.getHearingId()
.equals(hearingId)

){

hearings.remove(i);

found=true;

break;

}

}

if(!found){

throw new HearingNotFoundException(
"Hearing not found"
);

}

}



public void printCaseHearings(

String caseId

){

for(Hearing h:hearings){

if(

h.getCaseId()
.equals(caseId)

){

System.out.println(

h.getHearingId()

+

" "

+

h.getDate()

+

" "

+

h.getTimeSlot()

);

}

}

}



public void printDailySchedule(

String date

){

System.out.println(
"\nDaily Schedule"
);

for(Hearing h:hearings){

if(

h.getDate()
.equals(date)

){

System.out.println(

h.getHearingId()

+

" "

+

h.getRoomId()

+

" "

+

h.getTimeSlot()

);

}

}

}

}