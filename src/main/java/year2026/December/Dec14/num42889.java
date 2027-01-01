// https://school.programmers.co.kr/learn/courses/30/lessons/42889 Lv.1
package year2026.December.Dec14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class num42889 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int N = 5;
    int[] stages = {2, 1, 2, 6, 2, 4, 3, 3};
    int[] result = sol.solution(N, stages);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  public int[] solution(int N, int[] stages) {
    int[] answer = {};
    int[] unclear = new int[N + 1];
    int[] reach = new int[N + 1];
    Map<Integer, Double> map = new HashMap<>();

    reach[1] = stages.length;

    for (int stage : stages) {
      if(stage <= N) {
        unclear[stage]++;
      }
    }
    for (int i = 2; i <= N; i++) {
      reach[i] = reach[i - 1] - unclear[i - 1];
    }

    for (int i = 0; i < N; i++) {
      if(reach[i + 1] > 0) {
        double res = (double) unclear[i + 1] / reach[i + 1];
        map.put(i + 1, res);
      } else {
        map.put(i + 1, 0.0);
      }
    }

    List<Map.Entry<Integer, Double>> entryList = new ArrayList<>(map.entrySet());
    entryList.sort(
        Map.Entry.<Integer, Double>comparingByValue().reversed()
            .thenComparing(Map.Entry.comparingByKey())
    );

    answer = entryList.stream()
        .mapToInt(Map.Entry::getKey)
        .toArray();

    return answer;
  }
}