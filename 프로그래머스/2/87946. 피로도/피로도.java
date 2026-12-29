import java.util.*;

class Solution {
    public int solution(int k, int[][] dungeons) {
        boolean[] visited = new boolean[dungeons.length];
        return countMaxVisits(k, dungeons, visited);
    }
    
    private int countMaxVisits(int currentHp, int[][] dungeons, boolean[] visited) {
        int max = 0;
        for (int i = 0; i < dungeons.length; i++) {
            if (visited[i] || currentHp < dungeons[i][0]) continue;
            visited[i] = true;
            int visitable = countMaxVisits(currentHp - dungeons[i][1], dungeons, visited);
            visited[i] = false;
            
            max = Math.max(max, visitable + 1);
        }
        return max;
    }
}