package RestaurantOrderManagementSystem;

import java.util.Scanner;

public class RestaurantOrderManagement {
    public static void main(String[] args) {
        queueLinkedList<Order> orders = new queueLinkedList<>();
        orders.enqueue(new Order(101,"Ebyan","pasta",3.00));
        orders.enqueue(new Order(102,"kowther","pizza",15.00));
        orders.enqueue(new Order(103,"bushra","macaroni",2.00));

        System.out.println();
        System.out.println("All orders: " + orders.size());
        //display orders
        System.out.println();
        System.out.println("display orders: ");
        orders.printQueue();

        System.out.println();
        System.out.println("first order: ");
        System.out.println(orders.first());

        System.out.println();
        System.out.println("processed order: ");
        System.out.println(orders.dequeue());

        System.out.println();
        System.out.println("remaining orders:");
        System.out.println(orders.size());


        System.out.println();
        System.out.println("next process: ");
        System.out.println(orders.first());

        System.out.println();
        System.out.println("last order:");
        System.out.println(orders.last());

        System.out.println();
        System.out.println("clear orders:");
        orders.clear();

        System.out.println();
        System.out.println("remaining orders:");
        System.out.println(orders.size());
    }
}
