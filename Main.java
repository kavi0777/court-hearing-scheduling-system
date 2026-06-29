package com.wipro.chs.main;

import java.util.ArrayList;

import com.wipro.chs.entity.*;
import com.wipro.chs.service.*;

public class Main {

public static void main(
String[] args
){

try{

ArrayList<Case> cases=
new ArrayList<>();

cases.add(
new Case(
"C001",
"Property Dispute",
"Arun",
"Mahesh"
));

cases.add(
new Case(
"C002",
"Cheque Bounce",
"Sita",
"Ravi"
));

ArrayList<Hearing>
hearings=
new ArrayList<>();

SchedulingService
service=

new SchedulingService(
cases,
hearings
);



Hearing h1=

service.scheduleHearing(

"C001",
"J001",
"R101",
"2026-06-29",
"10AM"

);

System.out.println(
"Scheduled:"
+
h1.getHearingId()
);



service.printCaseHearings(
"C001"
);



service.printDailySchedule(
"2026-06-29"
);



System.out.println(
"\nCancelling..."
);

service.cancelHearing(
h1.getHearingId()
);

System.out.println(
"Cancelled"
);

}

catch(Exception e){

System.out.println(
e
);

}

}

}