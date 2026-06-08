import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Product {
    String itemName;
    int itemPrice;

    
     public Product(String itemName, int itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }
    @Override
    public String toString() {
        return itemName + "=" + itemPrice;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getItemPrice() {
        return itemPrice;
    }

    public void setItemPrice(int itemPrice) {
        this.itemPrice = itemPrice;
    }
}

public class DemoMethodReference {

    public static void main(String[] args) {

        List<String> skills = Arrays.asList(
                "Spring", "Django", "Cypress",
                "Jinja", "NUnit", "active MQ");

        // Method reference
        skills.sort(String::compareTo);

        // Printing using method reference
        skills.forEach(System.out::println);

        pojoRefer();
    }

    public static void pojoRefer() {

        List<Product> items = Arrays.asList(
                new Product("SSD", 5600),
                new Product("Pendrive", 800)
        );

        System.out.println("Before Sorting:");
        items.forEach(System.out::println);

        // Sorting using method reference
        items.sort(Comparator.comparing(Product::getItemName));

        System.out.println("After Sorting:");
        items.forEach(System.out::println);
    }
}