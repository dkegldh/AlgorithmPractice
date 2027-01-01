// https://school.programmers.co.kr/learn/courses/30/lessons/17682 Lv.1
package year2026.December.Dec19;

import java.util.Stack;

public class num17682 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String dartResult = "1S2D*3T";
    int result = sol.solution(dartResult);
    System.out.println(result);
  }
}

class Solution {
  public int solution(String dartResult) {
    int answer = 0;
    Stack<Integer> scoreSum = new Stack<>();
    int num = 0;

    for (int i = 0; i < dartResult.length(); i++) {
      char c = dartResult.charAt(i);

      if(Character.isDigit(c)) {
        num = num * 10 + (c - '0');
      } else if(c == 'S' || c == 'D' || c == 'T') {
        int p = (c == 'S') ? 1 : (c == 'D') ? 2 : 3;
        scoreSum.push((int) Math.pow(num, p));
        num = 0;
      } else if(c == '*') {
        int top = scoreSum.pop() * 2;
        if(!scoreSum.isEmpty()) {
          int below = scoreSum.pop() * 2;
          scoreSum.push(below);
        }
        scoreSum.push(top);
      } else {
        scoreSum.push(scoreSum.pop() * (-1));
      }
    }

    while (!scoreSum.isEmpty()) {
      answer += scoreSum.pop();
    }


    return answer;
  }
}