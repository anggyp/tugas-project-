public abstract class BaseOrder<T, U extends Number> implements IOrder<T, U> {
    protected T id;
    protected U price;
    protected String type;

    public BaseOrder(T id, U price, String type) {
        this.id = id;
        this.price = price;
        this.type = type;
    }

    @Override
    public T getId() {
        return id;
    }

    @Override
    public U getPrice() {
        return price;
    }

    @Override
    public String getType() {
        return type;
    }

    // abstract method (opsional custom behavior)
    public abstract void showDetail();
}