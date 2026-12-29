package listCollections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ArrayListDuplicates {
	public static void main(String[] args) {

		String str = "swiss";

		char[] ch = str.toCharArray();
		System.out.println(Arrays.toString(ch));

		Map<Character, Integer> map = new HashMap<>();
		for (char c : ch) {
			if (map.containsKey(c)) {
				map.put(c, map.get(c) + 1);
			} else {
				map.put(c, 1);
			}
		}

		for (Map.Entry<Character, Integer> m : map.entrySet()) {
			int n = m.getValue();
			if (n == 1) {
				System.out.println(m.getKey() + " " + m.getValue());
				break;
			}
		}

	}
}
