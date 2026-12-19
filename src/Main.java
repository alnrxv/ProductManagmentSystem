
public class Main {

    public static void main(String[] args) {

        Product[] products = new Product[5];


        products[0].setName("Phone");
        products[0].setCategory("Electronics");
        products[0].setPrice(250000);

        products[1] = new Product("Table", "Furniture", 45000);

        products[2] = new Product();
        products[2].setName("Pen");
        products[2].setCategory("Stationery");
        products[2].setPrice(500);

        products[3] = new Product("Headphones", "Electronics", 15000);

        products[4] = new Product("Backpack", "Accessories", 12000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }
    }
}
