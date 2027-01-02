// https://acmicpc.net/problem/1874
package year2027.January.Jan02;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class num1874 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    int initial = 1;
    boolean check = true;
    int[] nums = new int[num];
    Queue<String> out = new ArrayDeque<>();
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < num; i++) {
      nums[i] = sc.nextInt();
    }

    for (int i = 0; i < nums.length; i++) {
      while (initial <= nums[i]) {
        stack.push(initial);
        out.offer("+");
        initial++;
      }
      if(stack.peek().equals(nums[i])) {
        stack.pop();
        out.offer("-");
      } else {
        check = false;
        break;
      }
    }

    if(check) {
      while (!out.isEmpty()) {
        System.out.println(out.poll());
      }
    } else {
      System.out.println("NO");
    }
  }
}
