package RestaurantOrderManagementSystem;

import java.util.Scanner;

public class queueLinkedList <T> {
    private Node<T> Head;
    private Node<T> Tail;
    private int counter;

    public queueLinkedList(){
        Head= null;
        Tail=null;
        counter=0;
    }

    public boolean isEmpty(){
        return counter == 0;
    }

    public int size(){
        return counter;
    }

     public void enqueue(T element){
        Node<T> node = new Node<>(element);
        if(isEmpty()){
            Head = node;
            Tail = node;
        }
        else{
            Tail.setNext(node);
            Tail=node;
        }
         counter++;
     }

     public T dequeue() throws RuntimeException {
         if (isEmpty()) {
             throw new EmptyQueueException();
         }
         T result = Head.getElement();
         Head = Head.getNext();
         counter--;

         if (isEmpty()) {
             Tail = null;
         }
         return result;
     }

        public T first(){
            if(isEmpty()){
                throw new EmptyQueueException();
            }
             return Head.getElement();
         }
        public T last(){
            if(isEmpty()){
                throw new EmptyQueueException();
            }
             return Tail.getElement();
        }

         public void printQueue(){
           Node<T> current = Head;
           while(current != null){
               System.out.println(current.getElement());
               current=current.getNext();
           }
        }

    public void clear(){
        Head = null;
        Tail = null;
        counter=0;
        System.out.println("cleared!");
    }
}

