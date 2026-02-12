package DateAndTimeAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Formatted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//        Example 4: Format Date
        LocalDate date1 = LocalDate.now();
        String formatted = date1.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(formatted);

	}

}
