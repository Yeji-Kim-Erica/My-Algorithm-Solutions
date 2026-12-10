import java.util.*;
import java.util.Map.Entry;

class Solution {
    public int solution(String[][] clothes) {
        Map<String, Integer> candidates = new HashMap<>();
        for (String[] candidate : clothes) {
            String kind = candidate[1];
            Integer number = candidates.get(kind);
            candidates.put(kind, number == null ? 1 : number + 1);
        }
        
        int styles = 1;
        for (Entry<String, Integer> entry : candidates.entrySet()) {
            styles *= (entry.getValue() + 1);
        }
        return styles - 1;
    }
}