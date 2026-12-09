import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(arr[0]);
        
        for (int i = 1; i < arr.length; i++) {
            if (numbers.get(numbers.size() - 1) == arr[i]) {
                continue;
            }
            numbers.add(arr[i]);
        }
        
        int[] answer = numbers.stream()
            .mapToInt(Integer::intValue)
            .toArray();

        return answer;
    }
}