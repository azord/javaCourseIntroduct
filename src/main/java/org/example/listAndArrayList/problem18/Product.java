package org.example.listAndArrayList.problem18;

class Product {
    public int id;
    public String name;
    public int amount;
    public double price;

    public Product() {}
    public Product(int id, String name, int amount, double price) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    public void printInfo() {
        System.out.println(this.id + ". " +
                this.name + " | " + "amount: " + this.amount +
                " | " + "price: " + this.price + " OMR");
    }

}
