import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        Map<String, Integer> completionRunners = new HashMap<>();
        
        for (String completionRunner : completion) {
            Integer registered = completionRunners.get(completionRunner);
            if (registered == null) {
                completionRunners.put(completionRunner, 1);
            } else {
                completionRunners.put(completionRunner, registered + 1);
            }
        }
        
        for (String participantRunner : participant) {
            Integer completed = completionRunners.get(participantRunner);
            if (completed == null) {
                return participantRunner;
            }
            
            if (completed <= 1) {
                completionRunners.remove(participantRunner);
            } else {
                completionRunners.put(participantRunner, completed - 1);
            }
        }
        
        return completionRunners.keySet().iterator().next();
    }
}