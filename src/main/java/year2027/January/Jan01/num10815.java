// https://acmicpc.net/problem/10815
package year2027.January.Jan01;

import java.util.*;

public class num10815 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num1 = sc.nextInt();
    Set<Integer> num1List = new HashSet<>();
    for (int i = 0; i < num1; i++) {
      num1List.add(sc.nextInt());
    }

    int num2 = sc.nextInt();
    int[] num2Arr = new int[num2];
    int[] answer = new int[num2];
    for (int i = 0; i < num2; i++) {
      num2Arr[i] = sc.nextInt();
    }

    for (int i = 0; i < num2Arr.length; i++) {
      if(num1List.contains(num2Arr[i])) {
        answer[i] = 1;
      } else {
        answer[i] = 0;
      }
    }

    for (int num : answer) {
      System.out.print(num + " ");
    }
  }
}
