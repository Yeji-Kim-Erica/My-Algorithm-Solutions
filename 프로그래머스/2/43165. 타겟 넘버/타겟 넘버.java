class Solution {
    public int solution(int[] numbers, int target) {
        return countScenarios(numbers, target, 0, 0);
    }
    
    private int countScenarios(int[] numbers, int target, int index, int sum) {
        int p = sum + numbers[index] * 1;
        int n = sum + numbers[index] * -1;
        
        index++;
        
        if (index == numbers.length) {
            int scenarios = 0;
            if (p == target) scenarios++;
            if (n == target) scenarios++;
            return scenarios;
        }
        
        int positive = countScenarios(numbers, target, index, p);
        int negative = countScenarios(numbers, target, index, n);
        
        return positive + negative;
    }
}