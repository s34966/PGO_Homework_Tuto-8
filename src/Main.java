public class Main {
    public static void main(String[] args) {

        System.out.println("--- Exercise 1: User Validation ---");
        exercise1();

        System.out.println("\n--- Exercise 2: Service Price Calculator ---");
        exercise2();

        System.out.println("\n--- Exercise 3: Store Order ---");
        exercise3();

        System.out.println("\n--- Exercise 4: Library Account ---");
        exercise4();
    }

    static void exercise1() {
        UserValidator validator = new UserValidator();
        validator.addRule(form -> form.email().contains("@"));
        validator.addRule(form -> form.password().length() >= 8);
        validator.addRule(form -> form.age() >= 18);

        UserForm valid = new UserForm("anna@example.com", "secure123", 20);
        UserForm invalid = new UserForm("anna@example.com", "short", 15);

        System.out.println("Valid form:   " + validator.isValid(valid));
        System.out.println("Invalid form: " + validator.isValid(invalid));
    }

    static void exercise2() {
        ServiceOrder order = new ServiceOrder("Alpha Company", 10, 120.0);
        PriceCalculator calculator = new PriceCalculator();

        PriceStrategy standard = o -> o.hours() * o.hourRate();
        PriceStrategy discount = o -> o.hours() * o.hourRate() * 0.90;
        PriceStrategy weekend = o -> o.hours() * o.hourRate() * 1.25;

        System.out.println("Standard: " + calculator.calculate(order, standard));
        System.out.println("Discount: " + calculator.calculate(order, discount));
        System.out.println("Weekend:  " + calculator.calculate(order, weekend));
    }

    static void exercise3() {
        Order order = new Order("ORD-100", "Anna Kowalska");
        order.addItem(new Order.OrderItem("Keyboard", 249.99, 1));
        order.addItem(new Order.OrderItem("Mouse", 99.99, 2));

        OrderSummary summary = new OrderSummary(order.getOrderNumber(), order.getCustomerName(), order.total());

        System.out.println(summary);
    }

    static void exercise4() {
        LibraryAccount account = new LibraryAccount("John Smith", 3, 5);
        LibraryAccount.FineCalculator calculator = account.new FineCalculator();
        double fine = calculator.calculate();

        MessagePrinter printer = message -> System.out.println("[LIBRARY] " + message);
        printer.print("Reader: " + account.getReaderName() + ", fine: " + fine + " PLN");
    }
}