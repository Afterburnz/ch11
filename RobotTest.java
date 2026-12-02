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
	Robot r = new Robot("Calvin", 0, 0);
	for (int i = 0; i < 4; i++) {
		r.forward(5);
		r.turnRight();
	}
	}
}
