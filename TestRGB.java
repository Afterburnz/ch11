public class TestRGB {
	public static void main(String[] args) {
/* B3a */		
		/*
		RGBColor c0 = new RGBColor(255,0,0);
		RGBColor c1 = new RGBColor(5*255/6,0,1*255/6);
		RGBColor c2 = new RGBColor(4*255/6,0,2*255/6);
		RGBColor c3 = new RGBColor(3*255/6,0,3*255/6);
		RGBColor c4 = new RGBColor(2*255/6,0,4*255/6);
		RGBColor c5 = new RGBColor(255/6,0,5*255/6);
		RGBColor c6 = new RGBColor(0,0,255);
		System.out.println(c0.toHex() + " ; " + c0.toString());
		System.out.println(c1.toHex() + " ; " + c1.toString());
		System.out.println(c2.toHex() + " ; " + c2.toString());
		System.out.println(c3.toHex() + " ; " + c3.toString());
		System.out.println(c4.toHex() + " ; " + c4.toString());
		System.out.println(c5.toHex() + " ; " + c5.toString());
		System.out.println(c6.toHex() + " ; " + c6.toString());
		*/

/* B3b */
	/*
	 * Output:
	 * rgb(200, 100, 255)
	 * false
	 * true
	 * rgb(250,150,255)
	 * rgb(225,125,255)
	 * #1E8200
	 * true
	 * 
	 *   * Did the hex code print wrong because I inversed it even though I should not have.
	 * 
	 * (1) : Doing c2 = c1 means that both have the same reference. Therefore, changing c2 will change c1
	 * (2) : c1 == c3 checks if both have the same reference, which they don't
	 * 		 c1.equals(c3) checks the value of the RGB itself, which they do
	 * 		 That's why the first one prints false and second one prints true
	 * (3) : You need to do c4 = c4.inverse(). This is because c4 returns rather than changing the value.
	 * 
	 */
	RGBColor teal = new RGBColor(14, 91, 102);
	RGBColor amber = new RGBColor(155, 20, 88);
	RGBColor paper = new RGBColor(242, 243, 241);
	System.out.println(RGBColor.darkest(teal,amber,paper));
	System.out.println(RGBColor.darkest(paper, amber, teal));
	}
	
}
