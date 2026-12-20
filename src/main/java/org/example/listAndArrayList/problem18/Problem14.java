package org.example.listAndArrayList.problem18;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Problem14 {

    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int number = sc.nextInt();
            list.add(number);
        }
        //[1,5,6,7,-10, -20]
        int minimum = list.get(0); //1
        int maximum = list.get(0);

        for (Integer i : list) {
            if (minimum > i) {
                minimum = i; //minimum = -20
            }
            //[1,5,6,7,-10, -20]
            if (maximum < i) { //7 < -20
                maximum = i; //maximum = 7
            }
        }

        System.out.println("Min: " + minimum);
        System.out.println("Max: " + maximum);

    }
}
