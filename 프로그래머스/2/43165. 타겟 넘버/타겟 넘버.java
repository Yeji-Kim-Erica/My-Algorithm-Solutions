class Solution {
    public int solution(int[] numbers, int target) {
        int positive = countSenarios(numbers, target, 0, 1, 0);
        int negative = countSenarios(numbers, target, 0, -1, 0);
        return positive + negative;
    }
    
    private int countSenarios(int[] numbers, int target, int index, int sign, int sum) {
        sum += numbers[index] * sign;
        
        index++;
        
        if (index == numbers.length) {
            if (sum == target) {
                return 1;
            }
            return 0;
        }
        
        int positive = countSenarios(numbers, target, index, 1, sum);
        int negative = countSenarios(numbers, target, index, -1, sum);
        
        return positive + negative;
    }
}