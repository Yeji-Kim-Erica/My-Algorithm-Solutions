class Solution {
    public int solution(int[] numbers, int target) {
        return countScenarios(numbers, target, 0, 0);
    }
    
    private int countScenarios(int[] numbers, int target, int index, int sum) {
        if (index == numbers.length) {
            return sum == target ? 1 : 0;
        }
        
        int positive = countScenarios(numbers, target, index + 1, sum + numbers[index]);
        int negative = countScenarios(numbers, target, index + 1, sum - numbers[index]);
        
        return positive + negative;
    }
}