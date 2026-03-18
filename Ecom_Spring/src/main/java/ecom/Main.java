package ecom;

import ecom.config.AppConfig;
import ecom.controller.CartController;
import ecom.enums.UserMembership;
import ecom.model.CartItem;
import ecom.model.User;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        CartController cartController = context.getBean(CartController.class);

        // Create a User
        User user = new User(1, "Alice", UserMembership.Normal);

        // Create a CartItem with User injected
        CartItem item = new CartItem(101, "Laptop", new BigDecimal("75000.00"), 1, user);

        // 1. Add Item + User
        cartController.addItemWithUser(user, item);

        // Add another user + item
        User user2 = new User(2, "Bob", UserMembership.Premium);
        CartItem item2 = new CartItem(102, "Mouse", new BigDecimal("500.00"), 2, user2);
        cartController.addItemWithUser(user2, item2);

        // 2. Fetch All Items
        cartController.fetchAllItems();

        // 3. Fetch Items by Username
        cartController.fetchItemsByUsername("Alice");

        // 4. Delete an Item
        cartController.deleteItem(102);

        // Verify deletion
        cartController.fetchAllItems();

        context.close();
    }
}
