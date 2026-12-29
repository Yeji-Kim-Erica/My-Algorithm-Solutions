import java.util.*;

class Solution {
    public int solution(int k, int[][] dungeons) {        
        return countMaxVisits(k, dungeons, 0, 0);
    }
    
    private int countMaxVisits(int currentHp, int[][] candidates, int visits, int maxVisits) {
        int numberOfCandidates = candidates.length;
        
        if (numberOfCandidates == 1) {
            int requiredHp = candidates[0][0];
            int consumedHp = candidates[0][1];
            return Math.max(maxVisits, currentHp < requiredHp ? visits : visits + 1);
        }
        
        for (int i = 0; i < numberOfCandidates; i++) {
            int[] dungeon = candidates[i];
            int requiredHp = dungeon[0];
            int consumedHp = dungeon[1];
            
            if (currentHp < requiredHp) {
                maxVisits = Math.max(maxVisits, visits);
                continue;
            }
            
            int fromIndex = i;
            int toIndex = i + 1;
            
            int[][] remaining = new int[numberOfCandidates - 1][2];
            System.arraycopy(candidates, 0, remaining, 0, fromIndex);
            System.arraycopy(candidates, toIndex, remaining, fromIndex, numberOfCandidates - toIndex);
            maxVisits = countMaxVisits(currentHp - consumedHp, remaining, visits + 1, maxVisits);
        }
        
        return maxVisits;
    }
}