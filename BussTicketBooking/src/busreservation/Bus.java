package busreservation;

public class Bus {
	private int buss_no;
	private boolean ac;
	private int capacity;
	
	public Bus(int no, boolean ac, int cap){
		this.buss_no = no;
		this.ac = ac;
		this.capacity = cap;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int cap) {
		this.capacity = cap;
	}
	public int getBuss_no() {
		return buss_no;
	}
	public void setBuss_no(int no) {
		this.buss_no = no;
	}
	public boolean isAc() {
		return ac;
	}
	public void setAc(boolean ac) {
		this.ac = ac;
	}
	
	public void displayBusInfo() {
		System.out.println("Bus No:"+ buss_no+" Ac:"+ ac+" Total Capacity:"+ capacity);
	}
}
