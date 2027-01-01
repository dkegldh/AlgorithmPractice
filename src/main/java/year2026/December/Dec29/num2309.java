// https://www.acmicpc.net/problem/2309
package year2026.December.Dec29;

import java.util.*;

public class num2309 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<Integer> height = new ArrayList<>();
    int hab = 0;
    for (int i = 0; i < 9; i++) {
      height.add(sc.nextInt());
      hab += height.get(i);
    }

    for (int i = 0; i < height.size(); i++) {
      int a = hab;
      boolean check = false;
      for (int j = i + 1; j < height.size(); j++) {
        int n = height.get(i);
        int m = height.get(j);
        if((a - n - m) == 100) {
          height.remove(Integer.valueOf(n));
          height.remove(Integer.valueOf(m));
          check = true;
          break;
        }
      }
      if(check) {
        break;
      }
    }

    Collections.sort(height);

    for (int i = 0; i < height.size(); i++) {
      System.out.println(height.get(i));
    }
  }
}
