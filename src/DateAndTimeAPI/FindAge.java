package DateAndTimeAPI;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;



public class FindAge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		FIND AGE 
		LocalDate birthDate=LocalDate.of(1998,8,23);
		LocalDate toDay = LocalDate.now();
		
//		Case: 1
		Period Age = Period.between(birthDate, toDay);
        System.out.println("I am "+Age.getYears()+"yr/"+Age.getMonths()+" months/"+Age.getDays()+" Day year old");
//		Case :2
		List <Integer> Agee = new ArrayList<>();
				Agee.add(Period.between(birthDate, toDay).getYears());
				Agee.add(Period.between(birthDate, toDay).getMonths());
				Agee.add(Period.between(birthDate, toDay).getDays());
		        System.out.println("I am "+Agee+" year old");
		        
//		        Example 2: Add days, weeks, months
		        LocalDate date = LocalDate.now();
		        LocalDate future = date.plusMonths(2).minusDays(10);
		        System.out.println(future);
		        

		        
	}

}
