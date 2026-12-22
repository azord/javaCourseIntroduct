package org.example.listAndArrayList.problem7Advanced;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<String> names = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            names.add(name);
        }

        if (names.size() == 0) {
            System.out.println("EMPTY");
        }

        names.sort((p1, p2) -> Integer.compare(p2.length(), p1.length()));//descending order
        names.sort((p1, p2) -> Integer.compare(p1.length(), p2.length()));//ascending order

        for (String name : names) {
            System.out.println(name);
        }

    }
}
