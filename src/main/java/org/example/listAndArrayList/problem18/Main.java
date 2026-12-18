package org.example.listAndArrayList.problem18;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int amount = sc.nextInt();
            double price = sc.nextDouble();
            products.add(new Product(id, name, amount, price));
        }

        int searchId = sc.nextInt();
        boolean isFound = false;
        for (Product product : products) {
            if (product.id == searchId) {
                product.printInfo();
                isFound = true;
            } else {
                System.out.println("Product not found");
            }
            //N = 3
            //Product(1, nameA, ....)
            //Product(2, nameB, .....)
            //Product(3, nameC, .....)
            //searchId = 3
        }

        if (!isFound) {
            System.out.println("Product not found");
        }

    }
}
