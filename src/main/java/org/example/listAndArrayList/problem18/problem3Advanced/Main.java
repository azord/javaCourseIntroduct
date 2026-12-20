package org.example.listAndArrayList.problem18.problem3Advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> names = new ArrayList<>();

        for (int i = 0; i< n; i++) {
            String name = sc.next();
            names.add(name);
        }
        int k = sc.nextInt();
        List<String> nameGreaterThanK = new ArrayList<>();
        //for String length() - number of characters in String
        for (String name : names) {
            if (name.length() > k) {
                nameGreaterThanK.add(name);
            }
        }

        System.out.println(nameGreaterThanK);

    }
}
