// https://school.programmers.co.kr/learn/courses/30/lessons/77484 Lv.1
package year2026.December.Dec15;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class num77484 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int[] lottos = {44, 1, 0, 0, 31, 25};
    int[] win_nums = {31, 10, 45, 1, 6, 19};
    int[] result = sol.solution(lottos, win_nums);
    System.out.println(Arrays.toString(result));
  }
}

class Solution {
  public int[] solution(int[] lottos, int[] win_nums) {
    int[] answer = new int[2];
    int[] count = new int[2];
    int worst = 0;
    int plus = 0;
    List<Integer> winNums = new ArrayList<>();
    for (int num : win_nums) {
      winNums.add(num);
    }

    for (int num : lottos) {
      if(winNums.contains(num)) {
        worst++;
      }
      if(num == 0) {
        plus++;
      }
    }
    count[0] = worst + plus;
    count[1] = worst;

    for (int i = 0; i < count.length; i++) {
      switch (count[i]) {
        case 6:
          answer[i] = 1;
          break;
        case 5:
          answer[i] = 2;
          break;
        case 4:
          answer[i] = 3;
          break;
        case 3:
          answer[i] = 4;
          break;
        case 2:
          answer[i] = 5;
          break;
        default:
          answer[i] = 6;
      }
    }

    return answer;
  }
}