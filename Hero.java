public class Hero {
	private String name;
	private int HP;
	private int power;
	private int maxHP;
	private static int heroCount;
	
	Hero(String n, int maxHp, int p) {
		name = n;
		HP = maxHp;
		maxHP = maxHp;
		power = p;
		heroCount++;
	}
	
	public String getName() {
		return name;
	}
	
	public int getHp() {
		return HP;
	}
	
	public int getPower() {
		return power;
	}
	
	public static int getHeroCount() {
		return heroCount;
	}
	
	public boolean isDefeated() {
		if (getHp() == 0) {
			return true;
		}
		return false;
	}
	
	public void takeDamage(int amount) {
		if (HP < amount) {
			HP = 0;
		} else {
			HP -= amount;
		}
	}
	
	public void heal(int amount) {
		if (isDefeated() == false) {
			if (HP + amount > maxHP) {
				HP = maxHP;
			} else {
				HP += amount;
			}
		}
	}
	public boolean attack(Hero target) {
		if (target.toString().equals(toString())) {
			return false;
		}
		if (getHp() == 0 || target.getHp() == 0) {
			return false;
		}
		target.takeDamage(power);
		return true;
	}
	
	public String toString() {
		if (getHp() == 0) {
			return name + " [DEFEATED]";
		}
		return name + "[HP " + HP + "/" + maxHP + "]";
	}
	



}
