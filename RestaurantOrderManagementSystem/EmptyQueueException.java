package RestaurantOrderManagementSystem;

public class EmptyQueueException extends RuntimeException {
    public EmptyQueueException(){
        super("queue is empty");
    }

}
