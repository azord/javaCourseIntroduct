package org.example.listAndArrayList.problem9Advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int number = sc.nextInt();
            list.add(number);
        }

        Collections.sort(list);

        for (int i = n-2; i>= 0; i--) {
            if (!list.get(i).equals(list.get(n-1))) {
                System.out.println(list.get(i));
                return;
            }
        }

        System.out.println("NONE");

        //4 9 2 9 7
        //2 4 7 9  -> 7
        //5 5 5
        //5 5

        //6 10 4 3 2 10 9 10 1 10
        //1 2 3 4 6 9 10 10 10 10 -> 9

    }
}
