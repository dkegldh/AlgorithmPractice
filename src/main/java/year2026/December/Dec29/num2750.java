// https://acmicpc.net/problem/2750
package year2026.December.Dec29;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class num2750 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    Set<Integer> numSet = new HashSet<>();
    for (int i = 0; i < num; i++) {
      numSet.add(sc.nextInt());
    }
    List<Integer> numList = new ArrayList<>(numSet);
    numList.sort(Comparator.naturalOrder());
    for (int i = 0; i < numList.size(); i++) {
      System.out.println(numList.get(i));
    }
  }
}
