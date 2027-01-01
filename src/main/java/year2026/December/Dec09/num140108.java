// https://school.programmers.co.kr/learn/courses/30/lessons/140108 Lv.1
package year2026.December.Dec09;

public class num140108 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String s = "banana";
    int result = sol.solution(s);
    System.out.println(result);
  }
}

class Solution {
  public int solution(String s) {
    int answer = 0;
    int same = 0;
    int diff = 0;
    char c = s.charAt(0);
    for (int i = 0; i < s.length(); i++) {
      if(same == diff) {
        answer++;
        same = 0;
        diff = 0;
        c = s.charAt(i);
      }
      if(s.charAt(i) == c) {
        same++;
      } else {
        diff++;
      }
    }



    return answer;
  }
}