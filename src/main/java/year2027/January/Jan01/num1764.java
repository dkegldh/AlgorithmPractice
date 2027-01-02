// https://acmicpc.net/problem/1764
package year2027.January.Jan01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class num1764 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<String> nameList = new ArrayList<>();

    int num1 = sc.nextInt();
    int num2 = sc.nextInt();

    Set<String> nameSet = new HashSet<>();
    String[] nameArr = new String[num2];

    for (int i = 0; i < num1; i++) {
      nameSet.add(sc.next());
    }
    for (int i = 0; i < num2; i++) {
      nameArr[i] = sc.next();
    }

    for (String name : nameArr) {
      if(nameSet.contains(name)) {
        nameList.add(name);
      }
    }

    nameList.sort(Comparator.naturalOrder());

    System.out.println(nameList.size());
    for (int i = 0; i < nameList.size(); i++) {
      System.out.println(nameList.get(i));
    }
  }
}
