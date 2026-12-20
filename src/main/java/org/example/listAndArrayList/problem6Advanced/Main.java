package org.example.listAndArrayList.problem6Advanced;

import java.util.ArrayList;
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
        String target = sc.next();
        int firstIndex = n + 1;
        int lastIndex = -1;

        for (int i = 0; i < n; i++) {
            if (firstIndex == n + 1 && names.get(i).equals(target)) {
                firstIndex = i;
            }


            if (i > lastIndex && names.get(i).equals(target)) {
                lastIndex = i;
            }
        }

        if (firstIndex == n +1 && lastIndex == -1) {
            System.out.println("Not found");
        } else {
            System.out.println(firstIndex + " " + lastIndex);
        }
    }
}
