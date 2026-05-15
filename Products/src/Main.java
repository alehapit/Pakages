import model.Product;

public class Main {
    public static void main(String[] args) {
        Product product1 = new Product("Laptop", 1000.0);
        Product product2 = new Product("Smartphone", 500.0, 11);
        Product product3 = new Product();   

        product1.setQuantity(5);
        product1.sell(2);
        product1.restock(1);
        

        product3.setPrice(450.0);
        product3.setName("lE A");
        product3.setQuantity(10);

        product1.displayInfo();
        System.out.println("--------------Het 1---------------");
        product2.displayInfo();
        System.out.println("--------------Het 2---------------");
        product3.displayInfo();
        System.out.println("--------------Report---------------");
        Product.getTotalProducts();
        Product.getTotalProducts();
    }
}
