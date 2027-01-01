// https://school.programmers.co.kr/learn/courses/30/lessons/92341 Lv.2
package year2026.December.Dec20;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class num92341 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int[] fees = {180, 5000, 10, 600};
    String[] records = {"05:34 5961 IN", "06:00 0000 IN", "06:34 0000 OUT", "07:59 5961 OUT", "07:59 0148 IN", "18:59 0000 IN", "19:09 0148 OUT", "22:59 5961 IN", "23:00 5961 OUT"};
    int[] result = sol.solution(fees, records);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  public int[] solution(int[] fees, String[] records) {
    Map<String, LocalTime> map = new HashMap<>();
    Map<String, Long> time = new TreeMap<>();
    int count = 0;

    for (String s : records) {
      String[] split = s.split(" ");
      if(split[2].equals("IN")) {
        map.put(split[1], LocalTime.parse(split[0]));
      }
      if(split[2].equals("OUT")) {
        Duration diff = Duration.between(map.get(split[1]), LocalTime.parse(split[0]));
        long totalTime = diff.toMinutes();
        if(time.containsKey(split[1])) {
          time.put(split[1], time.getOrDefault(split[1], 0L) + totalTime);
        } else {
          time.put(split[1], totalTime);
        }
        map.remove(split[1]);
      }
    }
    for (Map.Entry<String, LocalTime> entry : map.entrySet()) {
      String key = entry.getKey();
      Duration diff = Duration.between(entry.getValue(), LocalTime.parse("23:59"));
      long totalTime = diff.toMinutes();
      time.put(key, time.getOrDefault(key, 0L) + totalTime);
    }
    int[] answer = new int[time.size()];

    for (Map.Entry<String, Long> entry : time.entrySet()) {
      long t = entry.getValue();
      if(t > fees[0]) {
        int fee = (int) Math.ceil((double) (t - fees[0]) / fees[2]);
        answer[count] = fees[1] + fee * fees[3];
      } else {
        answer[count] = fees[1];
      }
      count++;
    }


    return answer;
  }
}