package org.example.listAndArrayList.problem5Advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();//5
        List<String> names = new ArrayList<>();

        for (int i = 0; i< n; i++) { //read names 5 times
            String name = sc.next();
            names.add(name);
        }
        //names = [Ali, Dana, Ali, Amir, Ali], target = Ali
        //removes - position - 0, 2, 4
        // [Ali, Dana, Ali, Amir, Ali]
        // names.remove(Ali) -> [Dana, Ali, Amir, Ali]
        // names.remove(Ali) -> [Dana, Amir, Ali]
        // names.remove(Ali) -> [Dana, Amir]
        // [Ali, Dana, Ali, Amir, Ali]
        // names.remove(0) -> [Dana, Ali, Amir, Ali]

        String target = sc.next();
        List<Integer> targetNamesIndexes = new ArrayList<>();
        //[Ali, Dana, Ali, Amir, Ali] target - Ali

        for (int i = 0; i < n; i++) {
            if (names.get(i).equals(target)) {
                targetNamesIndexes.add(i); //
            }
        }
        //targetNamesIndexes = [0,2,4]
        // [Ali, Dana, Ali, Amir, Ali]
        // names.remove(4) -> [Ali, Dana,Ali,Amir]
        // names.remove(2) -> [Ali, Dana,Amir]
        // names.remove(0) -> [Dana, Amir]
        for (int i = targetNamesIndexes.size()-1; i>= 0; i--) {
            int index = targetNamesIndexes.get(i);
            names.remove(index);
            //names.remove(Object)
            //names.remove(int index)
        }
        System.out.println("Removed: " + targetNamesIndexes.size());
        System.out.println(names);

    }
}
