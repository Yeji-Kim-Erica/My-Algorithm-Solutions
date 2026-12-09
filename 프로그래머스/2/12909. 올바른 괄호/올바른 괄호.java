import java.util.*;

class Solution {
    boolean solution(String s) {
        Queue<String> letters = new LinkedList<>();
        for (String letter : s.split("")) {
            if (letter.equals("(")) {
                letters.offer(letter);
            } else {
                String removed = letters.poll();
                if (removed == null) {
                    return false;
                }
            }
        }
        return letters.size() > 0 ? false : true;
    }
}