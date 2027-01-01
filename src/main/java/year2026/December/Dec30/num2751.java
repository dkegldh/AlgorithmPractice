// https://acmicpc.net/problem/2751
package year2026.December.Dec30;

import java.util.Arrays;
import java.util.Scanner;

public class num2751 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int count  = sc.nextInt();
    int[] arr = new int[count];
    for (int i = 0; i < count; i++) {
      arr[i] = sc.nextInt();
    }

    Arrays.sort(arr);
    for (int num : arr) {
      System.out.println(num);
    }
  }
}
