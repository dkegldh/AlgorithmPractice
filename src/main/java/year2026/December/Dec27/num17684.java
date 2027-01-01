// https://school.programmers.co.kr/learn/courses/30/lessons/17684 Lv.2
package year2026.December.Dec27;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class num17684 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String msg = "KAKAO";
    int[] result = sol.solution(msg);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  public int[] solution(String msg) {
    List<Integer> answer = new ArrayList<>();
    List<String> dic = new ArrayList<>();

    for (char c = 'A'; c <= 'Z'; c++) {
      dic.add(String.valueOf(c));
    }

    int i = 0;
    while (i < msg.length()) {
      int j = i + 1;

      while (j <= msg.length() && dic.contains(msg.substring(i, j))) {
        j++;
      }

      String w = msg.substring(i, j - 1);

      answer.add(dic.indexOf(w) + 1);

      if (j <= msg.length()) {
        dic.add(msg.substring(i, j));
      }

      i += w.length();
    }

    return answer.stream().mapToInt(Integer::intValue).toArray();
  }
}