public class VirtualPet {
	private String name;
	private int hunger = 5;
	private int happiness = 5;

	public VirtualPet (String n) {
		name = n;
	}
	public VirtualPet (String n, int hu, int ha) {
		name = n;
		hunger = hu;
		happiness = ha;
	}
	
	public String getName () {
		return name;
	}
	public int getHunger() {
		return hunger;
	}
	public int getHappiness() {
		return happiness;
	}
	
	public void feed() {
		if (hunger <3) {
			hunger = 0;
		} else {
			hunger -=3;
		}
	}
	
	public void play () {
		happiness+=2;
		hunger+=1;
		if (happiness > 10) {
			happiness = 10;
		}
		if (hunger > 10) {
			hunger = 10;
		}
	}
	public boolean isHappy() {
		if (happiness >= 7 && hunger <= 4) {
			return true;
		}
		return false;
	}
	
	public String toString() {
		return name + " (hunger " + hunger + ", happiness " + happiness + ")";
	}
}
