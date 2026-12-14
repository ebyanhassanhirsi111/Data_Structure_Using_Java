package RestaurantOrderManagementSystem;

public class Order {
    private int orderID;
    private String customerName;
    private String foodName;
    private double price;

    public Order(int orderID, String customerName, String foodName , double price){
        this.orderID=orderID;
        this.customerName=customerName;
        this.foodName=foodName;
        this.price=price;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "Order: " +
                "orderID= " + orderID +
                "  customerName= " + customerName + '\'' +
                " foodName= " + foodName + '\'' +
                " price= " + price;
    }
}
