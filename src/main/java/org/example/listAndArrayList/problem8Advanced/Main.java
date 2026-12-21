package org.example.listAndArrayList.problem8Advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> firstList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            Integer number = sc.nextInt();
            firstList.add(number);
        }
        int m = sc.nextInt();

        List<Integer> secondList = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            Integer number = sc.nextInt();
            secondList.add(number);
        }

        List<Integer> mergedList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Integer number = firstList.get(i);
            if (!mergedList.contains(number)) {
                mergedList.add(number);
            }
        }

        for (int i = 0; i < m; i++) {
            Integer number = secondList.get(i);
            if (!mergedList.contains(number)) {
                mergedList.add(number);
            }
        }

        Collections.sort(mergedList);

        System.out.println(mergedList);

    }
}
