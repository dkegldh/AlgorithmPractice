// https://acmicpc.net/problem/2164
package year2027.January.Jan02;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class num2164 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    Queue<Integer> queue = new ArrayDeque<>();

    for (int i = 0; i < n; i++) {
      queue.offer(i + 1);
    }

    while (queue.size() != 1) {
      queue.poll();
      int out = queue.poll();
      queue.offer(out);
    }

    System.out.println(queue.peek());
  }
}
