public class RobotTest {
	/* B2a
	 * Bolt at (5, 7) facing N
	 * Bolt at (-5, 7) facing W
	 * 12
	 * 17
	 * 
	 * Got correct
	*/
	
	public static void main(String[] args) {
	/* B2b */
	/*
	Robot r = new Robot("Calvin", 0, 0);
	for (int i = 0; i < 4; i++) {
		r.forward(5);
		r.turnRight();
		}	
	System.out.println(r);
	System.out.println(r.getDistanceTravelled());
	*/
	/* B2c */
	/*
	Robot t = new Robot("Jimmy", 0, 0);
	Robot c = new Robot("Calvin", 1, 1);
	Robot.moveTo(c, -4, 7);
	Robot.moveTo(c,0,0);
	System.out.println(c);
	System.out.println(c.sameSpot(t));
	*/
	
	/* B2d */
	int moves = 0;
	int distMoved = 1;
	Robot c = new Robot("Calvin",0,0);
	Robot test = new Robot("Test", 0,0);
	
	while (c.distanceTo(test) < 20) {
		c.forward(distMoved);
		c.turnRight();
		moves++;
		distMoved++;
		}
	System.out.println(c);	
	System.out.println(moves);	
	System.out.println(c.getDistanceTravelled());	
	
	}
	
}
