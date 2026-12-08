public class Temperature {
	private double Temp;
	private boolean isCelcius;
	
	Temperature(double t) {
		Temp = t;
		isCelcius = true;
	}
	public static Temperature fromFahrenheit(double t) {
		t -= 32;
		t *= 5.0;
		t /= 9.0;
		Temperature newTemperature = new Temperature(t);
		return newTemperature;
	}
	public double getFahrenheit() {
		if (isCelcius) {
			return getCelsius() * 9.0/5.0 + 32;
		}
		return Temp;
	}
	public double getCelsius() {
		if (isCelcius) {
			return Temp;
		}
		return (getFahrenheit() - 32) * 5.0/9.0;
	}
	public boolean isFreezing() {
		if (getCelsius() <= 0) {
			return true;
		}
		return false;
	}
	public boolean warmerThan(Temperature other) {
		if (getCelsius() > other.getCelsius()) {
			return true;
		}
		return false;
	}
	public void warm (double amount) {
		Temp += amount;
	}
	public boolean equals(Temperature other) {
		return getCelsius() == other.getCelsius();
	}
	public String toString() {
		return getCelsius() + " C";
	}


}
