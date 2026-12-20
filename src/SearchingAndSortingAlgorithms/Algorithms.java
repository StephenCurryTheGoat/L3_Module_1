package SearchingAndSortingAlgorithms;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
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
		String longest = "";
		for(String word : words) {
			if(word.length() > longest.length()) {
				longest = word; 
			}
		}
		return longest;
			}
		public static boolean containsSOS(List<String> message) {
			for(String part : message) {
				if(part.contains("... --- ...")) {
					return true;
				}
			}
			return false;hdh
		}
		public static List<Double> sortScores(List<Double> results){
			List<Double> sorted = new ArrayList<>(results);
			Collections.sort(sorted);
			return sorted;
		}
		public static List<String> sortDNA(List<String> sequences){
			List<String> sorted = new ArrayList<>(sequences);
			sorted.sort((a, b) -> a.length()-b.length());
			return sorted;
		}
		public static List<String> sortWords(List<String> words){
			List<String> sorted = new ArrayList<>(words);
			Collections.sort(sorted);
			return sorted;
		}
	}
