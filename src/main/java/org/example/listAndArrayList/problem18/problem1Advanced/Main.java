package org.example.listAndArrayList.problem18.problem1Advanced;

import java.util.ArrayList;
import java.util.Collections;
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
        Collections.reverse(names);
        //Ayan, Dana, Amir, n = 3., 3/2 = 1
        //Amir, Dana, Ayan
        for (int i = 0; i < n/2;i++) {
            String tempName = names.get(n-1-i);
            names.set(n-1-i,names.get(i)); //names[2] = Ayan
            names.set(i, tempName); //names[0] = names[2], names[0] = Ayan
        }

        System.out.println(names);

        //[Tokyo, Moscow, Muscat, Paris] n = 4,
        // index = 0, index = 3 swap i = 0, n-1-i = 3
        // index = 1, index = 2 swap i = 1, n-1-i = 2
        //[Tokyo, Moscow, Muscat, Paris, Muscat,
        // New-York, Madrid, Istanbul, Rome, Almaty] n =10
        // i = 0, n-1-i = 9
        // i = 1, n-1-i = 8
        // i = 2, n-1-i = 7
        // i = 3, n-1-i = 6


    }
}
