package RestaurantOrderManagementSystem;

public class Node <T> {
    private T element;
    private Node<T> next;

    Node(){
        element=null;
        next=null;
    }

    Node(T element){
        this.element=element;
        next = null;
    }

    void setElement(T element){
        this.element=element;
    }
    void setNext(Node<T> next){
        this.next=next;
    }

    T getElement(){
        return element;
    }
    Node<T> getNext(){
        return next;
    }
}
