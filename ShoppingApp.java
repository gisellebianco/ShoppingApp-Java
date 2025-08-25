/* Giselle Bianco
 * Apr 14, 2024
 * ShoppingApp.java */

import java.util.ArrayList;
import java.util.Scanner;

class Product {
  int id;
  String name;
  double price;
  int stock;

  public Product(int id, String name, double price, int stock) {
    this.id = id;
    this.name = name;
    this.price = price;
    this.stock = stock;
  }
}

class CartItem {
  Product product;
  int quantity;

  public CartItem(Product product, int quantity) {
    this.product = product;
    this.quantity = quantity;
  }
}

class Cart {
  ArrayList<CartItem> items;

  public Cart() {
    this.items = new ArrayList<>();
  }

  public void addToCart(Product product, int quantity) {
    if (quantity <= product.stock) {
      CartItem item = new CartItem(product, quantity);
      items.add(item);
      product.stock -= quantity;
      System.out.println(quantity + " " + product.name + " added to cart!");
    } else {
      System.out.println("Insufficient stock for " + product.name + ". Only " + product.stock + " available.");
    }
  }

  public void viewCart() {
    if (items.isEmpty()) {
      System.out.println("Cart is empty!");
      return;
    }
    System.out.println("Cart Items:");
    double total = 0;
    for (CartItem item : items) {
      Product product = item.product;
      int qty = item.quantity;
      System.out.println("  - " + product.name + " (Quantity: " + qty + ", Price: $" + product.price * qty + ")");
      total += product.price * qty;
    }
    System.out.println("Total: $" + total);
  }

  public void removeItem(Product product) {
    for (int i = 0; i < items.size(); i++) {
      CartItem item = items.get(i);
      if (item.product.equals(product)) {
        int qty = item.quantity;
        items.remove(i);
        product.stock += qty;
        System.out.println(qty + " " + product.name + " removed from cart.");
        return;
      }
    }
    System.out.println(product.name + " not found in cart.");
  }
}

public class ShoppingApp {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    ArrayList<Product> products = new ArrayList<>();
    products.add(new Product(1, "Dress", 39.99, 10));
    products.add(new Product(2, "Shirt", 19.99, 20));
    products.add(new Product(3, "Pants", 24.99, 15));
    products.add(new Product(4, "Bathing Suit", 49.99, 8));
    products.add(new Product(5, "Socks", 6.99, 10));
    products.add(new Product(6, "Hat", 14.99, 12));

    Cart cart = new Cart();

    int choice;

    do {
      System.out.println("\nWelcome to Shopping App");
      System.out.println("1. Browse Products");
      System.out.println("2. View Cart");
      System.out.println("3. Remove Item from Cart");
      System.out.println("4. Exit");
      System.out.print("Enter your choice: ");
      choice = scanner.nextInt();

      switch (choice) {
        case 1:
          browseProducts(cart, products, scanner);
          break;
        case 2:
          cart.viewCart();
          break;
        case 3:
          removeItemFromCart(cart, products, scanner);
          break;
        case 4:
          System.out.println("Thank you for shopping!");
          break;
        default:
          System.out.println("Invalid Choice!");
      }
    } while (choice != 4);

    scanner.close();
  }

  private static void browseProducts(Cart cart, ArrayList<Product> products, Scanner scanner) {
    System.out.println("\nProducts:");
    for (Product product : products) {
      System.out.println("  - ID: " + product.id + ", Name: " + product.name + ", Price: $" + product.price + " (Stock: " + product.stock + ")");
    }

    System.out.println("\nEnter product ID to add to cart, or 0 to go back: ");
    int productId = scanner.nextInt();

    if (productId > 0) {
      Product selectedProduct = findProductById(products, productId);
      if (selectedProduct != null) {
        System.out.println("Enter quantity: ");
        int quantity = scanner.nextInt();
        cart.addToCart(selectedProduct, quantity);
      } else {
        System.out.println("Invalid product ID!");
      }
    }
  }

  private static Product findProductById(ArrayList<Product> products, int productId) {
    for (Product product : products) {
      if (product.id == productId) {
        return product;
      }
    }
    return null;
  }

  private static void removeItemFromCart(Cart cart, ArrayList<Product> products, Scanner scanner) {
    System.out.println("Enter product ID to remove: ");
    int productId = scanner.nextInt();

    Product productToRemove = findProductById(products, productId);
    if (productToRemove != null) {
      cart.removeItem(productToRemove);
    } else {
      System.out.println("Product not found in cart.");
    }
  }
}