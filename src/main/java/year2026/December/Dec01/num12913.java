// https://school.programmers.co.kr/learn/courses/30/lessons/12913 Lv.2
package year2026.December.Dec01;

public class num12913 {

  public static void main(String[] args) {
    Solution sol = new Solution();
    int[][] land = {{1,2,3,5}, {5,6,7,8}, {4,3,2,1}};
    int result = sol.solution(land);
    System.out.println(result);
  }
}

class Solution {
  int solution(int[][] land) {
    int n = land.length;
    int[][] dp = new int[n][4];

    for (int j = 0; j < 4; j++) {
      dp[0][j] = land[0][j];
    }

    for (int i = 1; i < n; i++) {
      for (int j = 0; j < 4; j++) {
        int best = 0;
        for (int k = 0; k < 4; k++) {
          // (빈칸 1) 윗줄의 k열이 j열과 다를 때만 dp[i-1][k]로 best를 갱신하세요
          if(j != k) {
            best = Math.max(best, dp[i - 1][k]);
          }
        }
        // (빈칸 2) dp[i][j]에 land[i][j] + best를 넣으세요
        dp[i][j] = land[i][j] + best;
      }
    }

    int answer = 0;
    for (int j = 0; j < 4; j++) {
      answer = Math.max(answer, dp[n - 1][j]);
    }
    return answer;
  }
}