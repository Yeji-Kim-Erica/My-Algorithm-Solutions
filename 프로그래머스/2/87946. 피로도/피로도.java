import java.util.*;

class Solution {
    public int solution(int k, int[][] dungeons) {
        boolean[] visited = new boolean[dungeons.length];
        return calculateMaxVistis(k, dungeons, visited);
    }
    
    private int calculateMaxVistis(int currentHp, int[][] dungeons, boolean[] visited) {
        int maxVisits = 0;
        int visits = 0;
        
        for (int i = 0; i < dungeons.length; i++) {
            int requiredHp = dungeons[i][0];
            int consumedHp = dungeons[i][1];
            
            if (visited[i] || requiredHp > currentHp) continue;
            
            visited[i] = true;
            int prevVisits = calculateMaxVistis(currentHp - consumedHp, dungeons, visited);
            visits = prevVisits + 1;
            maxVisits = Math.max(visits, maxVisits);
            
            visited[i] = false;
        }
        
        return maxVisits;
    }
}