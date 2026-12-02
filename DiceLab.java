public class DiceLab {
	public static void main(String[] args) {
/* B1 a. */
		/*
		Die a = new Die();
		Die b = new Die();
		int count = 0;
		for (int i = 0; i < 999; i++) {
				a.roll();
				b.roll();
				if (a.getValue() == b.getValue()) {
					count++;
				}
		}
		System.out.println("Count: " + count);
		System.out.println((double) count / 1000 * 100 + "%" );
		*/
		
/* B1 b */ 
	/*
	Die a = new Die();
	Die b = new Die();
	Die c = new Die();
	Die d = new Die();
	Die e = new Die();
	
	int count = 0;
	boolean found = false;
	while (found == false) {
		count++;
		a.roll();
		b.roll();
		c.roll();
		d.roll();
		e.roll();
		if (a.matches(b) && b.matches(c) && c.matches(d) && d.matches(e)) {
			found = true;
		}

		}
		System.out.println("Count: " + count);
		*/
		
/* B1 c */
		/*
		Die a = new Die(20);
		Die b = new Die();
		Die c = new Die();
		
		int d20Count = 0;
		int d6Count = 0;
		
		for (int i = 0; i < 10000; i++) {
			a.roll();
			b.roll();
			c.roll();
			
			if (a.getValue() >= 15) {
				d20Count++;
			}
			if (b.getValue() + c.getValue() >= 9) {
				d6Count++;
			}
		}
		System.out.println("d20 >= 15 count: " + d20Count);
		System.out.println("2d6 >= 9 count: " + d6Count);
		
		// Answer: The chance of getting a d20 roll to be >= 15 tends to be slightly higher than the chance of getting two d6 to add up to 9 or greater, averaging around 200-300 more count each run.
	*/
	}
}
