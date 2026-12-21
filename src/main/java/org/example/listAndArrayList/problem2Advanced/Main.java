package org.example.listAndArrayList.problem2Advanced;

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

        List<String> uniqueNames = new ArrayList<>();

        for (String name : names) {
            if (!uniqueNames.contains(name)) {
                uniqueNames.add(name);
            }
        }

        System.out.println(uniqueNames);

    }
}
