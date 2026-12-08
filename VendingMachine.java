public class VendingMachine {
	private int remaining;
	private String item;
	private int cost;
	private int credits;
	private static int totalSold;
	
	public VendingMachine(String i, int r, int c) {
		item = i;
		remaining = r;
		cost = c;
		credits = 0;
	}
	public int getTotalSold() {
			return totalSold;	
	}
	public String toString() {
			return item + ": " + remaining + " left @ " + cost + "c, credit 0c";
	}
	public int purchase() {
		if (credits < cost || remaining == 0) {
			return -1;
		} else {
			credits -= cost;
			remaining--;
			totalSold++;
			return credits;
		}
	}
	public boolean insert(int amount) {
		if (remaining == 0) {
			return false;
		} else {
			credits += amount;
			return true;
		}
	}
	public int getCredit() {
		return credits;
	}
	public int cancel() {
	int output = credits;
	credits = 0;
	return credits;
	}
	
}
	





