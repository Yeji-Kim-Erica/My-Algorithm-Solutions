class Solution {
    public int solution(int[] numbers, int target) {
        int[] answer = new int[1];
        
        countSenarios(numbers, target, 0, 1, 0, answer);
        countSenarios(numbers, target, 0, -1, 0, answer);
        
        return answer[0];
    }
    
    private void countSenarios(int[] numbers, int target, int index, int sign, int sum, int[] senarios) {
        sum += numbers[index] * sign;
        
        index++;
        
        if (index == numbers.length) {
            if (sum == target) {
                senarios[0] = senarios[0] + 1;
            }
            return;
        }
        
        countSenarios(numbers, target, index, 1, sum, senarios);
        countSenarios(numbers, target, index, -1, sum, senarios);
    }
}