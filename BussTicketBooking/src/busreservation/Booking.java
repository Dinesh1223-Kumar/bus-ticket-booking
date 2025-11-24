package busreservation;
import java.util.*;
import java.text.*;

public class Booking {
	String passengerName;
	int bus_no;
	Date date;
	
	public Booking(){
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the name fo passanger: ");
		passengerName = scan.nextLine();
		System.out.println("Enter bus no: ");
		bus_no = scan.nextInt();
		System.out.println("Enter the date dd-mm-yyyy");
		String dateInput = scan.next();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
		
		try {
			date = dateFormat.parse(dateInput);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public boolean isAvaliable(ArrayList<Booking> bookings, ArrayList<Bus> buses){
		int capacity = 0;
		for(Bus b : buses) {
			if(b.getBuss_no() == bus_no) {
				capacity = b.getCapacity();
			}
		}
		int booked = 0;
		for(Booking b : bookings) {
			if(b.bus_no == bus_no && b.date.equals(date)) {
				booked++;
			}
		}
		return booked < capacity?true : false;
	}
	
}
