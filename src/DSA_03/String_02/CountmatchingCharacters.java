package DSA_03.String_02;

import java.util.HashMap;

public class CountmatchingCharacters {
    // Bruteforce Solution

    public static int countMatchingCharsHashMap(String s1, String s2) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (char c : s1.toCharArray())
            map1.put(c, map1.getOrDefault(c, 0) + 1);
        for (char c : s2.toCharArray())
            map2.put(c, map2.getOrDefault(c, 0) + 1);
        int count = 0;
        for (char c : map1.keySet()) {
            if (map2.containsKey(c)) {
                count += Math.min(map1.get(c), map2.get(c));
            }
        }
        return count;
    }

}
