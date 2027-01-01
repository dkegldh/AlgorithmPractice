// https://school.programmers.co.kr/learn/courses/30/lessons/12927 Lv.3
package year2026.December.Dec03;

import java.util.Comparator;
import java.util.PriorityQueue;

public class num12927 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int n = 3;
    int[] works = {1, 1};
    long result = sol.solution(n, works);
    System.out.println(result);
  }
}

class Solution {
  public long solution(int n, int[] works) {
    long answer = 0;
    PriorityQueue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());

    for (int num : works) {
      queue.add(num);
    }

    for (int i = 0; i < n; i++) {
      if(!queue.isEmpty() && queue.peek() > 0) {
        int num = queue.poll() - 1;
        queue.add(num);
      }
    }
    int size = queue.size();

    for (int i = 0; i < size; i++) {
      if(!queue.isEmpty()) {
        answer += (long) Math.pow(queue.poll(), 2);
      }
    }

    return answer;
  }
}