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
	public static int getTotalSold() {
			return totalSold;	
	}
	public String toString() {
		return item + ": " + remaining + " left @ " + cost + "c, credit " + credits + "c";
	}
	public int purchase() {
		if (credits < cost || remaining == 0) {
			return -1;
		} else {
			int change = credits - cost;
			credits = 0;
			remaining--;
			totalSold++;
			return change;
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
	return output;
	}
	public boolean isSoldOut() {
		if (remaining == 0) {
			return true;
		} else {
			return false;
		}
	}
}
	




