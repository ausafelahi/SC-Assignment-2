import java.io.File;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DiscountService discountService = new DiscountService();
        LogService logService = new LogService();
        OrderService orderService = new OrderService(discountService, logService);
        ShippingService shippingService = new ShippingService();
        NotificationService notificationService = new NotificationService();
        SettingsLoader settingsLoader = new SettingsLoader();

        // Load settings
        File settingsFile = new File("settings.conf");
        UserType userType = settingsLoader.loadUserType(settingsFile);
        PaymentType paymentType = settingsLoader.loadPaymentType(settingsFile);

        // Create order request
        OrderRequest request = new OrderRequest(
                "Ali",
                101,
                2,
                999.99,
                "Karachi",
                true,
                "Handle carefully",
                LocalDate.of(2025, 11, 12));

        // Process order
        double total = orderService.processOrder(request, userType, paymentType);
        System.out.println("Final Total: " + total);

        // Discount check
        double discounted = discountService.applyDiscount(userType, 5000);
        System.out.println("Discounted total: " + discounted);

        // Shipping
        int shipping = shippingService.calculateShipping(35);
        System.out.println("Shipping cost: " + shipping);

        // Export logs
        logService.exportLogs("logs.txt");

        // Notify user
        notificationService.notifyUser("Ali", "Your order has been processed successfully!");
    }
}