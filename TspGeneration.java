import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class TspGeneration { 

	private ArrayList<TspIndividual> individuals;
	
	
	public TspGeneration(TspIndividual origin, int siz) {
		individuals = new ArrayList<TspIndividual>();
		individuals.add(origin);
		for (int i = 1; i < siz; i++) {
			TspIndividual clone = new TspIndividual(origin.getW(), origin.getH(), origin.getCities());
			clone.shuffle();
			individuals.add(clone);
		}
		
	}
	
	public boolean checkIfConsistentOrigin() {
		int orgX = individuals.get(0).getCity(0).getX();
		int orgY = individuals.get(0).getCity(0).getY();		
		for (int i = 1; i < individuals.size(); i++) {
			if (orgX != individuals.get(i).getCity(0).getX() ||
				orgY != individuals.get(i).getCity(0).getY()
				)
				return false;
		}
		return true;
	}
	public void printGen(boolean fullInfo) {
		System.out.println("printing a full generation");
		if (fullInfo) {
			for (int i = 0; i < individuals.size(); i++) {
				System.out.println("individual " + i);
				System.out.println(individuals.get(i));
			}
		}
		calculateAll();
		double totalRating = 0;
		double worstRating = 0;
		double bestRating = -1;
		for (TspIndividual t : individuals) {
			double thisRating = t.getTotalDistance();
			totalRating += thisRating;
			if (bestRating == -1 || thisRating > bestRating)
				bestRating = thisRating;
			if (thisRating < worstRating)
				worstRating = thisRating;
		}
		System.out.println("average rating of generation: " + totalRating/individuals.size());
		System.out.println("best rating of generation: " + bestRating);
		System.out.println("worst rating of generation: " + worstRating);
	}
	public TspIndividual getFirst() {
		return individuals.get(0);
	}
	public TspIndividual getLast() {
		return individuals.get((individuals.size())-1);
	}
	public TspIndividual getInd(int i) {
		return individuals.get(i);
	}
	
	public void calculateAll()  {
		for (TspIndividual i: individuals)
			i.calcTotalDistance();
	}
	public double averageScore() {
		double tot = 0;
		for (TspIndividual tspi : individuals) {
			tspi.calcTotalDistance();
			tot += tspi.getTotalDistance();
		}
		return tot/individuals.size();
	}
	public void sortGen() {
		sortGen(true);
	}
	
	public void sortGen(boolean best) {
		calculateAll();
		Collections.sort(individuals);
		if (!best)
			Collections.reverse(individuals);
	}
	public void evolveGen() {
		evolveGen(true);
	}	
	public void evolveGen(boolean best) {
		int size = individuals.size();
		Random r = new Random();
		ArrayList<TspIndividual> newIndividuals = new ArrayList<TspIndividual>();
		sortGen(best);
		newIndividuals.add(individuals.get(0)); //always keep best one!
		//populate with multiPointCrossOver
		for (int i = 1; i < size; i++)
		{
			//System.out.println("MPC");
			int mom = r.nextInt(size/3);
			int dad = r.nextInt(size/3);
			TspIndividual child = individuals.get(mom).multiPointCrossOver(individuals.get(dad));
			newIndividuals.add(child);
		}		
		//mutate half
		for (int i = 1; i < size/2; i++) {
			individuals.get(i).mutate();
		}
		//mutate a forth once more
		for (int i = 1; i < size/4; i++) {
			individuals.get(i).mutate();
		}
		/*
		System.out.println("new generation!!!!:");
		for (int i = 0; i < newIndividuals.size(); i++) {
			newIndividuals.get(i).calcTotalDistance();
			System.out.println("new individual " + i + "\n" + newIndividuals.get(i).toStrin());
		}
		*/
		individuals = newIndividuals;
		sortGen(best);
	}

}