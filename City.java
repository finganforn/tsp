import java.lang.Math;

public class City {
	private int x;
	private int y;

	public City(int xx, int yy) {
		x = xx;
		y = yy;
	}	
	public int getX() {
		return x;
	}
	public int getY() {
		return y;
	}
	public void setX(int xx) 
	{
		this.x = xx;
	}
	public void setY(int yy) {
		this.y = yy;
	}
	public double distance(City c) {
		int d1 = c.getX() - x;
		int d2 = c.getY() - y;
		if (d1 < 0) d1 = 1/d1;
		if (d2 < 0) d2 = 1/d2;
		
		return Math.sqrt(d1*d1+d2*d2);
	}
	public String citStr() {
		return "x:" + x + " y:" + y;
	}	
}