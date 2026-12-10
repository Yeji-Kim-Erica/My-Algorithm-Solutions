import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] answer = {};
        Queue<Integer> deploys = new LinkedList<>();
        for (int i = 0; i < progresses.length; i++) {
            int days = (int) Math.ceil((double) (100 - progresses[i]) / speeds[i]);
            deploys.offer(days);
        }
        
        List<Integer> workload = new ArrayList<>();
        int prev = deploys.poll();
        int work = 1;
        while(deploys.size() > 0) {
            int days = deploys.poll();
            if (days <= prev) {
                work++;
            } else {
                workload.add(work);
                work = 1;
                prev = days;
            }
        }
        workload.add(work);
        
        return workload.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}