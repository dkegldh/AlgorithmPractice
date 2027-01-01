// https://school.programmers.co.kr/learn/courses/30/lessons/17687 Lv.2
package year2026.December.Dec22;

import java.util.ArrayList;
import java.util.List;

public class num17687 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int n = 2;
    int t = 4;
    int m = 2;
    int p = 1;
    String result = sol.solution(n, t, m, p);
    System.out.println(result);
  }
}

class Solution {
  public String solution(int n, int t, int m, int p) {
    String answer = "";
    List<Character> list = new ArrayList<>();
    StringBuilder sb = new StringBuilder();

    for (int i = 0; list.size() < t * m; i++) {
      String base = Integer.toString(i, n).toUpperCase();
      for (int j = 0; j < base.length(); j++) {
        list.add(base.charAt(j));
      }
    }

    for (int i = p - 1; sb.length() < t; i += m) {
      sb.append(list.get(i));
    }

    answer = sb.toString();
    return answer;
  }
}