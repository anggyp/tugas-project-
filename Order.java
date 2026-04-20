public class Order<T, U extends Number> extends BaseOrder<T, U> {

    public Order(T id, U price, String type) {
        super(id, price, type);
    }

    @Override
    public void showDetail() {
        System.out.println("Order Type: " + type + 
                           ", ID: " + id + 
                           ", Price: " + price);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", price=" + price +
                ", type='" + type + '\'' +
                '}';
    }
}
