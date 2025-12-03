public class OrderService {
    private DiscountService discountService;
    private LogService logService;

    public OrderService(DiscountService discountService, LogService logService) {
        this.discountService = discountService;
        this.logService = logService;
    }

    public double processOrder(OrderRequest request, UserType userType, PaymentType paymentType) {
        int qty = request.isUrgent() ? request.getQuantity() + 1 : request.getQuantity();
        if (qty <= 0 || request.getPrice() <= 0) {
            throw new IllegalArgumentException("Invalid quantity or price");
        }

        double total = qty * request.getPrice();
        total = discountService.applyDiscount(userType, total);

        System.out.println("----- ORDER REPORT -----");
        System.out.println("User: " + request.getUserName());
        System.out.println("Product: " + request.getProductId());
        System.out.println("Quantity: " + qty);
        System.out.println("Total: " + total);
        System.out.println("Date: " + request.getDate());

        System.out.println("----- ORDER SUMMARY -----");
        System.out.println("User: " + request.getUserName());
        System.out.println("Total: " + total);

        logService.log("Order processed for " + request.getUserName());
        return total;
    }
}