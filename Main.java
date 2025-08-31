class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String msg) {
        super(msg);
    }
}

class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String msg) {
        super(msg);
    }
}

class Product {
    int id;
    String name;
    int quantity;

    Product(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }
}

class Inventory {
    Product[] products;

    Inventory(Product[] products) {
        this.products = products;
    }

    public void purchaseProduct(int productId, int qty) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.id == productId) {
                if (qty > p.quantity) {
                    throw new InsufficientStockException("Not enough stock for " + p.name);
                }
                p.quantity -= qty;
                System.out.println("Purchased " + qty + " of " + p.name + " | Remaining: " + p.quantity);
                return;
            }
        }
        throw new ProductNotFoundException("Product with ID " + productId + " not found!");
    }
}

public class Main {
    public static void main(String[] args) {
        Product[] items = {
            new Product(1, "Pen", 10),
            new Product(2, "Book", 5)
        };

        Inventory inv = new Inventory(items);

        try {
            inv.purchaseProduct(1, 3);
            inv.purchaseProduct(2, 10);
        } catch (ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
