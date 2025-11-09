import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        // constant for index compensation
        final int INDEX_COMPENSATION = 1;

        // stockLevels array
        int[] stockLevels = new int[5];
        stockLevels[0] = 100;
        stockLevels[1] = 150;
        stockLevels[2] = 200;
        stockLevels[3] = 250;
        stockLevels[4] = 300;

        // another way to initialize the array
        // int[] stockLevels = {100, 150, 200, 250, 300};

        // print stock levels
        System.out.println("Stock Levels:");
        for (int i = 0; i < stockLevels.length; i++) {
            System.out.printf("Product %d has %d units in stock.\n", i + INDEX_COMPENSATION, stockLevels[i]);
        }

        // calculate and print the sum of stock levels
        int totalStock = sumOfStock(stockLevels);
        System.out.printf("Total stock across all products: %d units.\n", totalStock);

        // productList
        List<String> productList = new ArrayList<>();
        productList.add("Laptop");
        productList.add("Smartphone");
        productList.add("Tablet");
        productList.add("Monitor");
        productList.add("Keyboard");

        // print product list
        System.out.print("\nProduct List:\n");
        for (int i = 0; i < productList.size(); i++) {
            System.out.printf("Product %d: %s\n", i + INDEX_COMPENSATION, productList.get(i));
        }

        // remove "Monitor" from productList
        productList.remove("Monitor");
        System.out.print("\nAfter removing Monitor:\n");
        for (int i = 0; i < productList.size(); i++) {
            System.out.printf("Product %d: %s\n", i + INDEX_COMPENSATION, productList.get(i));
        }

        findProduct(productList, "Tablet");
        findProduct(productList, "Monitor");

        // update stock level for product at index 2 (3rd product)
        int productIndex = 2;
        int newStockLevel = 180;
        System.out.printf("\nUpdating stock level for product %d:\n", productIndex + INDEX_COMPENSATION);
        System.out.println("Previous stock level: " + stockLevels[productIndex]);
        try {
            updateStockLevel(stockLevels, productIndex, newStockLevel);
            System.out.printf("Stock level for product %d updated to %d units.\n", productIndex + INDEX_COMPENSATION, newStockLevel);
            System.out.println("New stock level: " + stockLevels[2]);
        } catch (Exception e) {
            System.out.println("Error updating stock level: " + e.getMessage());
        }

        // get stock level for "Smartphone"
        String productName = "Smartphone";
        try {
            int stockLevel = getStockLevel(stockLevels, productList, productName);
            System.out.printf("\nStock level for %s: %d units.\n", productName, stockLevel);
        } catch (Exception e) {
            System.out.println("Error retrieving stock level: " + e.getMessage());
        }

        // Attempt to get stock level for a non-existing product
        productName = "Monitor";
        try {
            int stockLevel = getStockLevel(stockLevels, productList, productName);
            System.out.printf("\nStock level for %s: %d units.\n", productName, stockLevel);
        } catch (Exception e) {
            System.out.println("Error retrieving stock level: " + e.getMessage());
        }
    }

    /**
     * Get the stock level for a specific product.
     *
     * @param stockLevels array of stock levels
     * @param productList list of product names
     * @param productName name of the product
     * @return stock level of the specified product
     */
    public static int getStockLevel(int[] stockLevels, List<String> productList, String productName) {
        int index = productList.indexOf(productName);
        if (index != -1) {
            return stockLevels[index];
        } else {
            throw new IllegalArgumentException("Product not found: " + productName);
        }
    }

    /**
     * Check if a product is in the product list.
     *
     * @param productList list of product names
     * @param productName name of the product to find
     */
    private static void findProduct(List<String> productList, String productName) {
        if (productList.contains(productName)) {
            System.out.printf("\n%s is available in the product list.\n", productName);
        } else {
            System.out.printf("\n%s is not available in the product list.\n", productName);
        }
    }

    /**
     * Calculate the sum of stock levels.
     *
     * @param stockLevels array of stock levels
     * @return the total sum of stock levels
     */
    public static int sumOfStock(int[] stockLevels) {
        int sum = 0;
        for (int level : stockLevels) {
            sum += level;
        }
        return sum;
    }

    /**
     * Update the stock level for a specific product.
     *
     * @param stockLevels   array of stock levels
     * @param productIndex  index of the product in the stockLevels array
     * @param newStockLevel new stock level to set
     * @throws ArrayIndexOutOfBoundsException if the productIndex is invalid
     */
    public static void updateStockLevel(int[] stockLevels, int productIndex, int newStockLevel) {
        if (productIndex >= 0 && productIndex < stockLevels.length) {
            stockLevels[productIndex] = newStockLevel;
        } else {
            throw new ArrayIndexOutOfBoundsException("Invalid product index: " + productIndex);
        }
    }
}