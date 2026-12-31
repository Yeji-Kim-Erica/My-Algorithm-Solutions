import java.util.*;

class Solution {
    public int solution(int k, int[][] dungeons) {
        boolean[] visited = new boolean[dungeons.length];
        return calculateMaxVistis(k, dungeons, visited, 0);
    }
    
    private int calculateMaxVistis(int currentHp, int[][] dungeons, boolean[] visited, int maxVisits) {
        for (int i = 0; i < dungeons.length; i++) {
            int requiredHp = dungeons[i][0];
            int consumedHp = dungeons[i][1];
            
            if (visited[i] || requiredHp > currentHp) continue;
            
            visited[i] = true;
            maxVisits = calculateMaxVistis(currentHp - consumedHp, dungeons, visited, maxVisits);
            
            visited[i] = false;
        }
        
        int visits = 0;
        for (int i = 0; i < visited.length; i++) {
            if (visited[i]) visits++;
        }
        
        return Math.max(visits, maxVisits);
    }
}