package org.example.listAndArrayList.problem4Advanced;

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
        int i = sc.nextInt();
        int j = sc.nextInt();

        if (i < 0 || j >= n) {
            System.out.println("Invalid index");
        } else {
            String tempName = names.get(j);
            names.set(j, names.get(i));
            names.set(i, tempName);
            System.out.println(names);
        }


    }
}
