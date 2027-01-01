// https://school.programmers.co.kr/learn/courses/30/lessons/160586 Lv.1
package year2026.December.Dec17;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class num160586 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String[] keymap = {"AA"};
    String[] target = {"B"};
    int[] result = sol.solution(keymap, target);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  public int[] solution(String[] keymap, String[] targets) {
    List<Integer> counts = new ArrayList<>();
    Map<Character, Integer> map = new HashMap<>();

    for (int i = 0; i < keymap.length; i++) {
      for (int j = 0; j < keymap[i].length(); j++) {
        if(map.containsKey(keymap[i].charAt(j)) && map.getOrDefault(keymap[i].charAt(j), Integer.MIN_VALUE) > j) {
          map.put(keymap[i].charAt(j), j + 1);
        }
        if(map.containsKey(keymap[i].charAt(j))) {
          continue;
        }
        map.put(keymap[i].charAt(j), j + 1);
      }
    }

    for (int i = 0; i < targets.length; i++) {
      int count = 0;
      for (int j = 0; j < targets[i].length(); j++) {
        if(map.containsKey(targets[i].charAt(j))) {
          count += map.get(targets[i].charAt(j));
        } else {
          counts.add(-1);
          break;
        }
        if(j == (targets[i].length() - 1)) {
          counts.add(count);
        }
      }
    }

    int[] answer = counts.stream().mapToInt(Integer::intValue).toArray();

    return answer;
  }
}