import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        
        Queue<Integer> processes = new LinkedList<>();
        List<Integer> prioritiesInOrder = new ArrayList<>();
        
        for (int i = 0; i < priorities.length; i++) {
            int priority = priorities[i];
            prioritiesInOrder.add(priority);
            processes.offer(i);
        }
        
        Collections.sort(prioritiesInOrder);
        Collections.reverse(prioritiesInOrder);
        
        int turn = 1;
        int maxPriority = prioritiesInOrder.removeFirst();
        
        while (processes.size() > 0) {
            int processLocation = processes.poll();
            int priority = priorities[processLocation];
            
            if (priority == maxPriority) {
                if (processLocation == location) {
                    return turn;
                } else {
                    maxPriority = prioritiesInOrder.removeFirst();
                    turn++;
                }
            } else {
                processes.offer(processLocation);
            }
        }
        
        return turn;
    }
}