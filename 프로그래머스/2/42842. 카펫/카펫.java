class Solution {
    public int[] solution(int brown, int yellow) {
        int[] answer = new int[2];
        
        for (int yellowRow = yellow; yellowRow > 0; yellowRow--) {
            if (yellow % yellowRow != 0) continue;
            
            int yellowCol = yellow / yellowRow;
            
            int row = yellowRow + 2;
            int col = yellowCol + 2;
            
            if (row * col - yellow == brown) {
                answer[0] = row;
                answer[1] = col;
                return answer;
            }
        }
        
        return answer;
    }
}