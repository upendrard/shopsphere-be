package com.shopsphere;

public class StoreDemo {
    public static void main(String[] args) {
        Product dosa = new Product("Dosa", 40.0, 5);
        Product idli = new Product("Idli", 15.0, 6);

        System.out.println(dosa.name + " available? " + dosa.isAvailable()
                + " | 2 bill: Rs. " + dosa.billFor(2));
        System.out.println(idli.name + " available? " + idli.isAvailable()
                + " | 2 bill: Rs. " + idli.billFor(2));
    }
}