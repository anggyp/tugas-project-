public interface IOrder <T, U extends Number> {
    T getId();
    U getPrice();
    String getType();
} 