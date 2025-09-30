import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class TspIndividual implements Comparable<TspIndividual>{
	
	private int height;
	private int width;
	private ArrayList<City> cities;
	private double totalDist;
	
	public TspIndividual(int citiesAmount, int w, int h) {
		height = h;
		width = w;
		totalDist = 0;
		cities = new ArrayList<City>();
		for (int i = 0; i < citiesAmount; i++) {
			int x1 = (int) (Math.random()*width);
			int y1 = (int) (Math.random()*height);
			cities.add(new City(x1, y1));
		}
		
	}
	public TspIndividual(int w, int h, ArrayList<City> cits) {
		height = h;
		width = w;
		totalDist = 0;
		cities = new ArrayList<City>();
		totalDist = 0;
		for (City c : cits) {
			cities.add(new City(c.getX(), c.getY()));
		}
	}
	public TspIndividual multiPointCrossOver(TspIndividual father) {
		
		/*
		boolean incest = true;
		for (int k = 0; k < this.cities.size() && k < father.getCities().size() && incest; k++) {
			if (this.cities.get(k).getX() != father.getCity(k).getX() ||
				this.cities.get(k).getY() != father.getCity(k).getY()
				)
				incest = false;
		}
		
		if (incest) {
			System.out.println("IDENTICAL PARENTS X(");
			//System.out.println(this.toStrin());
			//System.out.println(father.toStrin());
		}
		else {
			System.out.println("DIFFERENT parents :D");
			//System.out.println(this.toStrin());
			//System.out.println(father.toStrin());
		}
		*/
		
		TspIndividual res = new TspIndividual(this.width, this.height, this.cities);
		Random r = new Random();
		int momsize = this.cities.size();
		int dadsize = father.getCities().size();
		int lowestMax = momsize;
		if (dadsize < lowestMax)
			lowestMax = dadsize;
		lowestMax--;
		int indexA = r.nextInt(1, lowestMax);
		int indexB = r.nextInt(1, lowestMax);
		int i = 0;
		while (indexA == indexB && i < 100) {
			if (i == 98) {
				System.out.println("FAILSAFE TRIGGERED");
				return this; //ge upp och ge tillbaka en oförändrad klon
			}
			indexA = r.nextInt(1, lowestMax);
			indexB = r.nextInt(1, lowestMax);
		}
		if (indexA > indexB)
		{
			int temp = indexA;
			indexA = indexB;
			indexB = temp;			
		}
		int indexFA = r.nextInt(1, lowestMax+1 - (indexB - indexA));
		int indexFB = indexFA + indexB-indexA;
		
		int offset = indexFA - indexA;
		
		
		
		
		//System.out.println("cross dads " + indexFA + "->" + indexFB + " to moms " + indexA + "->" + indexB + " offset is " + offset + " momsize is " + momsize);
		
			
		//exempel dad 3-4-5
		//till mom 5-6-7
		//
		/*
		//kopiera mor till barn
		backup barn[5] coords
		far[5] coords skriv över på barn[3]
		barn har nu dubletter av dessa coords
		hitta index för var
		lägg in sparade coords		
		*/	
		for (int j = indexA; j <= indexB; j++)
		{			
			int tempX = res.cities.get(j).getX();
			int tempY = res.cities.get(j).getY();
			//System.out.println("backing up values x" + tempX + "y" + tempY);
			int newX = father.getCity(j+offset).getX();
			int newY = father.getCity(j+offset).getY();
			if (tempX != newX && tempY != newY) {
				//System.out.println("putting in new values x" + newX + "y" + newY);
				res.cities.get(j).setX(newX);
				res.cities.get(j).setY(newY);
				
				//nu ska den ha dubletter!!!!
				int xCoord = res.indexOfCoords(newX, newY, j);			
				res.cities.get(xCoord).setX(tempX);
				res.cities.get(xCoord).setY(tempY);
			}
			else
			{
				//System.out.println("SAME COORDS!!!");
			}
			
		}
		
		
		
		return res;
	}
	public int indexOfCoords(int x, int y, int ignoreIndex) {
		for (int i = 0; i < cities.size(); i++) {
			if (cities.get(i).getX() == x && cities.get(i).getY() == y && i != ignoreIndex)
				return i;
		}
		System.out.println("ERROR INC, DIDNT FIND " + x + "x" + y);
		return 0;
	}
	
	public void shuffle() {
		int orgX = cities.get(0).getX();
		int orgY = cities.get(0).getY();
		Collections.shuffle(cities);
		int indexOfOrgCity = -1;
		for (int i = 0; i < cities.size() && indexOfOrgCity == -1; i++) {
			if (cities.get(i).getX() == orgX && cities.get(i).getY() == orgY )
				indexOfOrgCity = i;
		}
		if (indexOfOrgCity > 0)
			Collections.swap(cities, 0, indexOfOrgCity);
		
		
	}
	public void mutate() {
		Random r = new Random();
		int rnd1 = r.nextInt(1, getSize());
		int rnd2 = r.nextInt(1, getSize());
		while (rnd1 == rnd2) rnd2 = r.nextInt(getSize());
		Collections.swap(cities, rnd1, rnd2);
	}
	public int getSize() {
		return cities.size();
	}
	public ArrayList<City> getCities() {
		return cities;
	}
	public City getCity(int i) {
		return cities.get(i);
	}
	public int getW() {
		return width;
	}
	public int getH() {
		return height;
	}
	public void calcTotalDistance() {
		int citiesAmount = cities.size();
		totalDist = getCity(citiesAmount-1).distance(getCity(0));
		for (int i = 1; i < citiesAmount; i++) {
			totalDist += getCity(i).distance(getCity(i-1));
		}
	}
	public double getTotalDistance() {
		return totalDist;
	}
	
	@Override
	public String toString() {
		String res = "TSP.TOSTR()\n";
		for (int i = 0; i < cities.size(); i++) {
			res +=  "i"+i+" "+cities.get(i).getX() + "x" + cities.get(i).getY() + "\n";
		}
		res += "rating: " + totalDist;
		return res;
	}
	
	@Override
    public int compareTo(TspIndividual other) {
		this.calcTotalDistance();
		other.calcTotalDistance();
        return Double.compare(this.totalDist, other.totalDist);
    }
}