package view;

import controller.ProductController;
import model.Product;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        try {
            ProductController controller = new ProductController();
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== PRODUCT MANAGEMENT ===");
                System.out.println("1. Add Product");
                System.out.println("2. View All");
                System.out.println("3. Update Price");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int ch = sc.nextInt();

                switch (ch) {
                    case 1 -> {
                        System.out.print("Enter name, price, quantity: ");
                        controller.add(sc.next(), sc.nextDouble(), sc.nextInt());
                    }
                    case 2 -> {
                        List<Product> list = controller.viewAll();
                        list.forEach(System.out::println);
                    }
                    case 3 -> {
                        System.out.print("Enter product id & new price: ");
                        controller.update(sc.nextInt(), sc.nextDouble());
                    }
                    case 4 -> {
                        System.out.print("Enter product id to delete: ");
                        controller.delete(sc.nextInt());
                    }
                    case 5 -> {
                        System.out.println("Goodbye!");
                        System.exit(0);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
