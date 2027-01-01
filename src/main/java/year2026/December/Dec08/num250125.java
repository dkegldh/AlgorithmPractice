// https://school.programmers.co.kr/learn/courses/30/lessons/250125 Lv.1
package year2026.December.Dec08;

public class num250125 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    String[][] board = {{"blue", "red", "orange", "red"}, {"red", "red", "blue", "orange"}, {"blue", "orange", "red", "red"}, {"orange", "orange", "red", "blue"}};
    int h = 1;
    int w = 1;
    int result = sol.solution(board, h, w);
    System.out.println(result);
  }
}

class Solution {
  public int solution(String[][] board, int h, int w) {
    int answer = 0;
    int[] dh = {-1, 1, 0, 0};
    int[] dw = {0, 0, -1, 1};
    String color = board[h][w];

    for (int i = 0; i < 4; i++) {
      int a = h + dh[i];
      int b = w + dw[i];
      if(a >= 0 && a < board.length && b >= 0 && b < board[0].length && board[a][b].equals(color)) {
        answer++;
      }
    }

    return answer;
  }
}