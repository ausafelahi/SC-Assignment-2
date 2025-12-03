import java.io.File;
import java.util.Scanner;

public class SettingsLoader {
    public UserType loadUserType(File file) {
        try (Scanner s = new Scanner(file)) {
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.startsWith("U")) {
                    int type = Integer.parseInt(line.substring(2));
                    switch (type) {
                        case 1:
                            return UserType.REGULAR;
                        case 2:
                            return UserType.PREMIUM;
                        case 3:
                            return UserType.VIP;
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println("Settings not loaded");
        }
        return UserType.REGULAR;
    }

    public PaymentType loadPaymentType(File file) {
        try (Scanner s = new Scanner(file)) {
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (line.startsWith("P")) {
                    String type = line.substring(2);
                    switch (type) {
                        case "CASH":
                            return PaymentType.CASH;
                        case "CARD":
                            return PaymentType.CARD;
                        case "BANK":
                            return PaymentType.BANK;
                        default:
                            return PaymentType.OTHER;
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println("Settings not loaded");
        }
        return PaymentType.OTHER;
    }
}