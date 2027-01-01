// https://school.programmers.co.kr/learn/courses/30/lessons/43164 Lv.3
package year2026.December.Dec11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class num43164 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String[][] tickets = {{"ICN", "JFK"}, {"HND", "IAD"}, {"JFK", "HND"}};
    String[] result = sol.solution(tickets);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  private boolean[] used;
  private List<String> path = new ArrayList<>();
  private boolean found = false;

  private void dfs(String cur, String[][] tickets) {
    path.add(cur);
    if(path.size() == tickets.length + 1) {
      found = true;
      return;
    }

    for (int i = 0; i < tickets.length; i++) {
      if(!used[i] && tickets[i][0].equals(cur)) {
        used[i] = true;
        dfs(tickets[i][1], tickets);
        if(found) {
          return;
        }
        used[i] = false;
      }
    }

    if(!found) {
      path.remove(path.size() - 1);
    }
  }

  public String[] solution(String[][] tickets) {
    used = new boolean[tickets.length];
    Arrays.sort(tickets, (a, b) -> a[1].compareTo(b[1]));
    dfs("ICN", tickets);

    return path.toArray(new String[0]);
  }
}