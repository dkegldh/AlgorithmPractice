// https://acmicpc.net/problem/10773
package year2027.January.Jan02;

import java.util.Scanner;
import java.util.Stack;

public class num10773 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int count = sc.nextInt();
    Stack<Integer> stack = new Stack<>();
    int answer = 0;

    for (int i = 0; i < count; i++) {
      int num = sc.nextInt();
      if(num != 0) {
        stack.push(num);
      } else {
        stack.pop();
      }
    }

    if(!stack.isEmpty()) {
      int size = stack.size();
      for (int i = 0; i < size; i++) {
        answer += stack.pop();
      }
    }

    System.out.println(answer);
  }
}
