package il.ac.tau.cs.software1.collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;
public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<Character, Map<String, Integer>>();
		for (int i = 0; i < mapsList.size(); i++) {
			Map<Character, Set<String>> map = mapsList.get(i);
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> valueSet = entry.getValue();
				if (!counts.containsKey(key)) {
					counts.put(key, new HashMap<String, Integer>());
				} 
				Map<String, Integer> innerMap = counts.get(key);
				for (String value : valueSet) {
					if (!innerMap.containsKey(value)) {
						innerMap.put(value, 1);
					}
					else {
						innerMap.put(value, innerMap.get(value) + 1);
					}
				}
			}
		}
		Map<Character, Integer> result = new HashMap<Character, Integer>();
		for (Character key : counts.keySet()) {
					Map<String, Integer> innerMap = counts.get(key);
					int max = 0; 
					for (String value : innerMap.keySet()) {
						int count = innerMap.get(value);
						if (count > max) {
							max = count;
						}
					}
					result.put(key, max);
				}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new java.util.ArrayList<Integer>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				double cosA = Math.cos(a % p);
				double cosB = Math.cos(b % p);
				if (cosA < cosB) {
					return -1;
				}
				else if (cosA > cosB) {
					return 1;
				}
				else {
					return 0;
				}
			}
		};
		Collections.sort(result, comparator);
		return result;
	}
}
