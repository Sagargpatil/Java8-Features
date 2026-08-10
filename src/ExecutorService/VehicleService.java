package ExecutorService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VehicleService implements Runnable {

	private String vehicleName;

	public VehicleService(String vehicleName) {
		super();
		this.vehicleName = vehicleName;
	}
	
	@Override
	public void run() {
		
		System.out.println(vehicleName +"is being serviced by"+Thread.currentThread().getName());
		
		try {
			Thread.sleep(2000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println(vehicleName +"is being serviced by"+Thread.currentThread().getName());
	}
	
	
} 

class VehicleServiceCenter{
	public static void main(String args[]) {
		ExecutorService serviceCenter = Executors.newFixedThreadPool(2);
		serviceCenter.submit(new VehicleService("car"));
		serviceCenter.submit(new VehicleService("Bike"));
		serviceCenter.submit(new VehicleService("Truck"));
		serviceCenter.submit(new VehicleService("Jeep"));
		
		serviceCenter.shutdown();
	}
}
