// https://school.programmers.co.kr/learn/courses/30/lessons/42628 Lv.3
package year2026.December.Dec06;

import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class num42628 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String[] operations = {"I -45", "I 653", "D 1", "I -642", "I 45", "I 97", "D 1", "D -1", "I 333"};
    int[] result = sol.solution(operations);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  public int[] solution(String[] operations) {
    Deque<Integer> deque = new LinkedList<>();

    for (int i = 0; i < operations.length; i++) {
      String[] order = operations[i].split(" ");
      if(order[0].equals("I")) {
        deque.add(Integer.parseInt(order[1]));
      } else if(!deque.isEmpty()) {
        Collections.sort((List<Integer>) deque);
        if(order[1].equals("1")) {
          deque.pollLast();
        } else {
          deque.pollFirst();
        }
      }
    }

    if(deque.isEmpty()) {
      return new int[]{0, 0};
    }
    Collections.sort((List<Integer>) deque);

    return new int[]{deque.peekLast(), deque.peekFirst()};
  }
}