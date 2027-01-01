// https://school.programmers.co.kr/learn/courses/30/lessons/92335 Lv.2
package year2026.December.Dec26;

public class num92335 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int n = 437674;
    int k = 3;
    int result = sol.solution(n, k);
    System.out.println(result);
  }
}

class Solution {
  public int solution(int n, int k) {
    int answer = 0;
    String base = Integer.toString(n, k);
    String[] divide = base.split("0");

    for (int i = 0; i < divide.length; i++) {
      boolean check = true;
      if(divide[i].isEmpty()) {
        continue;
      }
      long num = Long.parseLong(divide[i]);
      if(num > 1) {
        for (long j = 2; j * j <= num; j++) {
          if(num % j == 0) {
            check = false;
            break;
          }
        }
        if(check) {
          answer++;
        }
      }
    }

    return answer;
  }
}