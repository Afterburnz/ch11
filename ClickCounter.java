public class ClickCounter {
	private int count;
	private int capacity;
	private boolean full;
	
	ClickCounter(int cap) {
		capacity = cap;
		count = 0;
	}
	
	public int getCount() {
		return count;
	}
	public boolean isFull() {
		if (getCount() < capacity) {
			return false;
		}
		return true;
	}
	public void click() {
		if (getCount() < capacity) {
			count++;
		}
	}
	public void reset() {
		count = 0;
	}
	public String toString() {
		return "Count: " + getCount() + "/" + capacity;
	}
	


}
