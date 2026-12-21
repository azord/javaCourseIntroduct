package org.example.listAndArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class problem10Advanced {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Integer> listN = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int number = sc.nextInt();
            listN.add(number);
        }

        int m = sc.nextInt();
        List<Integer> listM = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int number = sc.nextInt();
            listM.add(number);
        }

        List<Integer> commonValues = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            Integer number = listN.get(i);
            if (listM.contains(number) && !commonValues.contains(number)) {
                commonValues.add(number);
            }
        }

        System.out.println(commonValues);

    }
}
