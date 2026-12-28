package module_2.array1D.sliding_window;

import java.util.Scanner;

public class window_sum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int target = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i =0; i < target; i++){
            sum += arr[i];
        }

        System.out.println(sum);

        for (int i = target; i < arr.length; i++){
            sum = sum - arr[i - target] + arr[i];

            System.out.println(sum);
        }
    }
}
