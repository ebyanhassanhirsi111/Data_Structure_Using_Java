Restaurant Order Management System

A Java console application that manages restaurant orders using a Linked Queue (FIFO - First In, First Out) data structure.

• New orders are added at the rear.
• Orders are processed from the front.

Project Structure

DataStructureUsingJava/
└── src/
    └── RestaurantOrderManagementSystem/
        ├── Node.java
        ├── Order.java
        ├── EmptyQueueException.java
        ├── queueLinkedList.java
        └── RestaurantOrderManagement.java   (main class)

How to Run

1. Open the project in IntelliJ IDEA.
2. Open RestaurantOrderManagement.java.
3. Click Run.
4. Choose an option from the menu.

Menu

Option	Operation
1	Add Order (enqueue)
2	Display All Orders (printQueue)
3	Display First Order (first)
4	Display Last Order (last)
5	Process First Order (dequeue)
0	Exit

1. Enqueue (Add an order at the rear)

Adds a new order to the end of the queue.

Code:![enqueue elements](screenshots/enqueue.png)

Output: ![enqueue result](screenshots/enqueueResult.png)

2. Dequeue (Process the first order)

Removes and returns the order at the front of the queue.

Code: ![dequeue](screenshots/dequeue.png)

Output: ![dequeue result](screenshots/dequeuResult.png)

3. First (Display the first order)

Shows the order at the front of the queue without removing it.

Code: ![first element](screenshots/first.png)

Output: ![first output](screenshots/firstOutput.png)

4. Last (Display the last order)

Shows the order at the rear of the queue without removing it.

Code: ![last element](screenshots/last.png)

Output: ![last result](screenshots/lastResult.png)

5. PrintQueue (Display all orders)

Prints all pending orders from front to rear.

Code: ![print queue](screenshots/printQueue.png)

Output: ![all result output](screenshots/AlOutput.png)

All Results

Full program run showing all operations together.
