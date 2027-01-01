// https://acmicpc.net/problem/10814
package year2026.December.Dec30;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class num10814 {

  static class Person {
    int age = 0;
    String name;
    public Person(int age, String name) {
      this.age = age;
      this.name = name;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<Person> people = new ArrayList<>();
    int count = sc.nextInt();
    for (int i = 0; i < count; i++) {
      people.add(new Person(sc.nextInt(), sc.next()));
    }

    people.sort(Comparator.comparingInt(p -> p.age));

    for (int i = 0; i < count; i++) {
      int age = people.get(i).age;
      String name = people.get(i).name;
      System.out.println(age  + " " + name);
    }
  }
}
