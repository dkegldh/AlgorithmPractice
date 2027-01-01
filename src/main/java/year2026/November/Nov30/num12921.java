// https://school.programmers.co.kr/learn/courses/30/lessons/12921 Lv.1
package year2026.November.Nov30;

import java.util.ArrayList;
import java.util.List;

public class num12921 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int n = 10;
    int result = sol.solution(n);
    System.out.println(result);
  }
}

class Solution {
  public int solution(int n) {
    int answer = 0;
    List<Integer> numList = new ArrayList<>();

    for (int i = 2; i <= n; i++) {
      double root = Math.sqrt(i);
      boolean check = true;
      for (int j = 2; j <= root; j++) {
        if(i % j == 0) {
          check = false;
          break;
        }
      }
      if(check) {
        numList.add(i);
      }
    }

    answer = numList.size();
    return answer;
  }
}