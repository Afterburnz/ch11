public class Temperature {
	private double Temp;
	private boolean isCelcius;
	
	Temperature(double t) {
		Temp = t;
		isCelcius = true;
	}
	public void fromFahrenheit(double t) {
		t -= 32;
		t *= 5.0;
		t /= 9.0;
	}
	public double getFahrenheit() {
		if (isCelcius) {
			return getCelcius() * 9.0/5.0 + 32;
		}
		return Temp;
	}
	public double getCelcius() {
		if (isCelcius) {
			return Temp;
		}
		return (getFahrenheit() - 32) * 5.0/9.0;
	}
	public boolean isFreezing() {
		if (getCelcius() == 0) {
			return true;
		}
		return false;
	}
	public boolean warmerThan(Temperature other) {
		if (getCelcius() > other.getCelcius()) {
			return true;
		}
		return false;
	}
	public void warm (double amount) {
		Temp += amount;
	}


}
