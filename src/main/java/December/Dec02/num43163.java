// https://school.programmers.co.kr/learn/courses/30/lessons/43163 Lv.3
package December.Dec02;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class num43163 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String begin = "hit";
    String target = "cog";
    String[] words = {"hot", "dot", "dog", "lot", "log", "cog"};
    int result = sol.solution(begin, target, words);
    System.out.println(result);
  }
}

class Solution {
  private boolean isOneDiff(String a, String b) {
    int diff = 0;
    for (int i = 0; i < a.length(); i++) {
      if(a.charAt(i) != b.charAt(i)) {
        diff++;
      }
    }
    return diff == 1;
  }

  public int solution(String begin, String target, String[] words) {
    boolean[] check = new boolean[words.length];
    Queue<String> queue = new ArrayDeque<>();
    Queue<Integer> steps = new ArrayDeque<>();

    queue.add(begin);
    steps.add(0);

    while(!queue.isEmpty()) {
      String cur = queue.poll();
      int step = steps.poll();

      if(cur.equals(target)) {
        return step;
      }

      for (int i = 0; i < words.length; i++) {
        if(!check[i] && isOneDiff(cur, words[i])) {
          check[i] = true;
          queue.add(words[i]);
          steps.add(step + 1);
        }
      }
    }

    return 0;
  }
}