import java.util.ArrayList;
import java.util.List;

public class OrderRepository<T, U extends Number> {
    private List<IOrder<T, U>> orders = new ArrayList<>();

    public void addOrder(IOrder<T, U> order) {
        orders.add(order);
    }

    public void displayOrders() {
        for (IOrder<T, U> order : orders) {
            System.out.println(order);
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (IOrder<T, U> order : orders) {
            total += order.getPrice().doubleValue();
        }
        return total;
    }

    public IOrder<T, U> getMaxPriceOrder() {
        if (orders.isEmpty()) return null;

        IOrder<T, U> max = orders.get(0);

        for (IOrder<T, U> order : orders) {
            if (order.getPrice().doubleValue() > max.getPrice().doubleValue()) {
                max = order;
            }
        }
        return max;
    }
}
