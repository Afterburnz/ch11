public class Duration {
	private int seconds;
	private int minutes;
	private int hours;
	private int totalSeconds = seconds + 60*minutes + 3600*hours;
	
	Duration(int h, int m, int s) {
		seconds = s;
		minutes = m;
		hours = h;
	}
	Duration(int totalSeconds) {
		hours = totalSeconds / 3600;
		minutes = hours / 60;
		seconds = minutes % 60;
	}
	
	public int getHours() {
		return hours;
	}
	public int getMinutes() {
		return minutes;
	}
	public int getSeconds() {
		return seconds;
	}
	public int getTotalSeconds() {
		return hours * 3600 + minutes * 60 + seconds;
	}
	public Duration add(Duration other) {
		int h = hours + other.getHours();
		int m = minutes + other.getMinutes();
		int s = seconds + other.getSeconds();
		Duration newDuration = new Duration(h,m,s);
		return newDuration;
	}
	public void increment(int secs) {
		seconds += secs;
		if (seconds > 60) {
			minutes += seconds / 60;
			seconds = seconds % 60;
		}
		if (minutes > 60) {
			hours += minutes / 60;
			minutes = minutes % 60;
		}
	}
	public boolean equals(Duration other) {
		if (getTotalSeconds() == other.getTotalSeconds()) {
			return true;
		}
		return false;
	}
	public String toString() {
		return hours + ":" + Duration.twoDigits(minutes) +":" + Duration.twoDigits(seconds);
	}
	public static String twoDigits(int n) {
		if (n >= 10) {
			return "" + n;
		}
		return "0" + n;
	}
	
	
}
