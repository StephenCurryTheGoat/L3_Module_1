package SearchingAndSortingAlgorithms;

import static org.junit.Assert.assertEquals;

import java.util.List;

public class Algorithms {
	public static int findBrokenEgg(List<String> eggs) {
	for(int i = 0; i < eggs.size(); i++) {
if(eggs.get(i).equals("cracked")) {
	return i;
}

}
return -1;

	
	//Add other methods here
	}
	public static int countPearls(List<Boolean> oysters) {
		int count = 0;
		for(boolean hasPearl : oysters) {
			if(hasPearl) {
				count++;
			}
		}
		return count;
	}
	public static double findTallest(List<Double> peeps) {
		double tallest = 0;
		for(double height : peeps) {
			if(height > tallest){
				tallest = height;
			}
		}
		return tallest;
	}
	public static String findLongestWord(List<String> words) {
		
	}
}